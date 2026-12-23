class TwoSum {
    Map<Integer, Integer> numMap;
    public TwoSum() {
        this.numMap = new HashMap<>();
    }
    public void add(int number) {
        this.numMap.put(number, this.numMap.getOrDefault(number,0) + 1);
    }
    public boolean find(int value) {
        for(Map.Entry<Integer, Integer> entry: this.numMap.entrySet()){
            int num = entry.getKey();
            if(num != value - num){
                if(this.numMap.containsKey(value - num)){
                    return true;
                }
            }
            else{
                if(this.numMap.get(num) > 1){
                    return true;
                }
            }
        }
        return false;
    }
}
