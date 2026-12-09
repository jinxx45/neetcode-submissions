class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        //Count each nums
        HashMap<Integer,Integer> countOfNumsMap = new HashMap<>();
        for(int i: nums){
            countOfNumsMap.put(i, countOfNumsMap.getOrDefault(i,0)+1);
        }
        //Get unique numbers
        ArrayList<Integer> uniqueNumbers = new ArrayList<>(countOfNumsMap.keySet());
        //Sort it according to Frequency
        Collections.sort(uniqueNumbers,(num1,num2)-> countOfNumsMap.get(num2) - countOfNumsMap.get(num1));

        int [] topK = new int[k];

        for(int i=0; i<k; i++){
            topK[i] = uniqueNumbers.get(i);
        }

        return topK;



    }
}
