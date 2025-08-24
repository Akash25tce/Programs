import requests
import pandas as pd
from datetime import datetime
import time
import pytz

# Configuration
PROMETHEUS_URL = "http://localhost:9090"  # Update if your Prometheus server is different
QUERY = '100 - (avg by(instance) (rate(node_cpu_seconds_total{mode="idle"}[5m])) * 100)'  # CPU usage percentage
OUTPUT_CSV = "cpu_usage_yesterday.csv"  # Output file name
STEP = "15s"  # Resolution of data points
LOCAL_TZ = "Asia/Kolkata"  # India Standard Time (IST)

# Function to query Prometheus
def query_prometheus(query, start_time, end_time, step):
    url = f"{PROMETHEUS_URL}/api/v1/query_range"
    params = {
        "query": query,
        "start": start_time,
        "end": end_time,
        "step": step
    }
    response = requests.get(url, params=params)
    response.raise_for_status()
    return response.json()

# Function to convert Prometheus data to DataFrame
def prometheus_to_dataframe(data):
    records = []
    for result in data["data"]["result"]:
        metric = result["metric"]
        for value in result["values"]:
            timestamp, value = value
            record = {
                "timestamp": pd.to_datetime(timestamp, unit="s"),
                "cpu_usage_percent": float(value),
                "instance": metric.get("instance", "unknown")
            }
            records.append(record)
    return pd.DataFrame(records)

# Main execution
def main():
    # Define yesterday 7 AM to 8 AM in IST
    tz = pytz.timezone(LOCAL_TZ)
    start_time = datetime(2025, 4, 14, 7, 0, 0)  # April 14, 2025, 7:00 AM IST
    end_time = datetime(2025, 4, 14, 8, 0, 0)    # April 14, 2025, 8:00 AM IST

    # Convert to UTC timestamps (Prometheus uses UTC)
    start_time_utc = tz.localize(start_time).astimezone(pytz.UTC)
    end_time_utc = tz.localize(end_time).astimezone(pytz.UTC)
    start_timestamp = int(start_time_utc.timestamp())
    end_timestamp = int(end_time_utc.timestamp())

    # Query Prometheus
    print(f"Querying Prometheus for CPU usage: {QUERY}")
    data = query_prometheus(QUERY, start_timestamp, end_timestamp, STEP)

    # Convert to DataFrame
    df = prometheus_to_dataframe(data)
    if df.empty:
        print("No CPU usage data returned. Check your query, Node Exporter setup, or time range.")
        return

    # Convert UTC timestamps back to IST for CSV
    df["timestamp"] = df["timestamp"].dt.tz_localize("UTC").dt.tz_convert(LOCAL_TZ)

    # Save to CSV
    df.to_csv(OUTPUT_CSV, index=False)
    print(f"CPU usage data saved to {OUTPUT_CSV}")

if __name__ == "__main__":
    main()