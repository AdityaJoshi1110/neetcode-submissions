class TimeMap {

    private Map<String, ArrayList<TimeStampValue>> entriesByKey;

    private static class TimeStampValue {          // ✅ removed ()
        public int timeStamp;
        public String value;

        TimeStampValue(int time, String value) {
            this.timeStamp = time;
            this.value = value;
        }
    }

    public TimeMap() {
        entriesByKey = new HashMap<>();            // ✅ HashMap
    }

    public void set(String key, String value, int timestamp) {
        if (!entriesByKey.containsKey(key)) {      // ✅ containsKey
            entriesByKey.put(key, new ArrayList<>());
        }
        entriesByKey.get(key).add(new TimeStampValue(timestamp, value));
    }

    public String get(String key, int timestamp) {
        if (!entriesByKey.containsKey(key)) return "";   // ✅ containsKey

        ArrayList<TimeStampValue> timeStampValues = entriesByKey.get(key);  // ✅ name
        Optional<TimeStampValue> match =
            binarySearchTimestamp(timeStampValues, timestamp);

        if (match.isEmpty()) {
            return "";
        }
        return match.get().value;
    }

    private Optional<TimeStampValue> binarySearchTimestamp(
            ArrayList<TimeStampValue> arr, int target) {
        int left = 0, right = arr.size() - 1;
        int matchIndex = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            TimeStampValue cur = arr.get(mid);
            if (cur.timeStamp <= target) {         // ✅ timeStamp
                matchIndex = mid;                  // valid, look for a later one
                left = mid + 1;
            } else {
                right = mid - 1;                   // too late, go left
            }
        }

        if (matchIndex == -1) {
            return Optional.empty();
        }
        return Optional.of(arr.get(matchIndex));
    }
}