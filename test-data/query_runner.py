
import pandas as pd
import requests
import time

# CSV file path
CSV_FILE = "QA_Test_Set_query_only.csv"

# API URL
API_URL = "http://localhost:8080/api/chat/chat"

# Read CSV
df = pd.read_csv(CSV_FILE)

# Create result column if it doesn't exist
if "result" not in df.columns:
    df["result"] = ""

# Process each query
for index, row in df.iterrows():

    query = row["query"]

    if pd.isna(query) or not str(query).strip():
        continue

    try:
        response = requests.get(
            API_URL,
            params={"query": query},
            headers={"Accept": "application/json"},
            timeout=120
        )

        response.raise_for_status()

        # Save API response
        try:
            df.at[index, "result"] = response.json()
        except ValueError:
            df.at[index, "result"] = response.text

        print(f"Processed row {index + 1}: SUCCESS")

    except requests.exceptions.RequestException as e:
        df.at[index, "result"] = f"ERROR: {str(e)}"
        print(f"Processed row {index + 1}: FAILED - {e}")

    # Save after every row to avoid losing progress
    df.to_csv(CSV_FILE, index=False)

    time.sleep(0.5)

print("All queries processed!")
