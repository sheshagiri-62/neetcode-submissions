class TimeMap {
    class timestampedvalue{
    int timestamp;
    String value;
    public timestampedvalue(int timestamp,String value){
        this.timestamp=timestamp;
        this.value=value;
    }
}
Map <String, ArrayList<timestampedvalue>> entries;
    public TimeMap() {
        entries=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        entries.putIfAbsent(key, new ArrayList<>());
        entries.get(key).add(new timestampedvalue(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if(!entries.containsKey(key)){
            return "";
        }

        List<timestampedvalue> list = entries.get(key);
        int left=0;
        int right=list.size()-1;
        String result="";
        int mid;
        while(left<=right){
            mid=mid = left + (right - left) / 2;
            timestampedvalue entry = list.get(mid);
            if (entry.timestamp <= timestamp) {

                result = entry.value;

                // Maybe there's a later valid timestamp
                left = mid + 1;
            }

            else {

                // Current timestamp is too large
                right = mid - 1;
            }
        }

        return result;
        }}
    

