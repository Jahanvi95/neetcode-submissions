class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> frequencyMap = new HashMap<Integer,Integer>();
        for(int num : nums){
            frequencyMap.put(num,frequencyMap.getOrDefault(num,0)+1);
        }

        List<Integer>[] bucket = new List[nums.length+1];
        for(int key :frequencyMap.keySet()){
            int frequency = frequencyMap.get(key);
            if(bucket[frequency] == null)
              bucket[frequency] = new ArrayList();

            bucket[frequency].add(key);  
        }

        int[] count = new int[k];
        int counter = 0;
        for(int i=bucket.length-1;i>=0 && counter<k;i--){
            if(bucket[i]!=null){
                for(Integer j :bucket[i]){
                  count[counter++] = j;
                }
            }
        }
        return count;
        
    }
}
