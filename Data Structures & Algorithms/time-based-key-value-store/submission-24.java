class Stored {
    public String value;
    public int timestamp;

    public Stored(String value, int timestamp) {
        this.value = value;
        this.timestamp = timestamp;
    }
}

class TimeMap {
    Map<String, List<Stored>> index = new HashMap<>();

    public TimeMap() {}
    
    public void set(String key, String value, int timestamp) {
        if (index.containsKey(key)) {
            index.get(key).add(new Stored(value, timestamp));
        } else {
            List<Stored> l = new ArrayList<>();
            l.add(new Stored(value, timestamp));
            index.put(key, l);
        }
        
    }
    
    public String get(String key, int timestamp) {
        if (!index.containsKey(key)) {
            return "";
        }

        List<Stored> list = index.get(key);
        if (list.size() == 1) {
            return list.get(0).timestamp <= timestamp ? list.get(0).value : "";
        }

        int l = 0;
        int r = list.size() - 1;

        while (l < r) {
            int m = l + ((r - l) / 2);
            if (list.get(m).timestamp > timestamp) {
                r = m - 1;
            } else if (list.get(m + 1).timestamp < timestamp) {
                l = m + 1;
            } else {
                // m <= timestamp <= m + 1
                if (list.get(m + 1).timestamp == timestamp) {
                    return list.get(m + 1).value;
                }
                return list.get(m).value;
            }
        }
        System.out.println(r);

        return list.get(l).timestamp <= timestamp ? list.get(l).value : "";
    }
}
