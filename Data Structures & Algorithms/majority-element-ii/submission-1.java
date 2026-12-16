class Solution {
        public List<Integer> majorityElement(int[] nums) {
                Map<Integer, Integer> freq = new HashMap<>();
                        int n = nums.length;
                                int threshold = n/3;

                                        for(int num:nums){
                                                    freq.put(num, freq.getOrDefault(num,0)+1);
                                                            }
                                                                    List<Integer> result = new ArrayList<>();
                                                                            for(Map.Entry<Integer,Integer> entry: freq.entrySet()){
                                                                                        if(entry.getValue()>threshold){
                                                                                                        result.add(entry.getKey());
                                                                                                                    }
                                                                                                                            }
                                                                                                                                    return result;
                                                                                                                                        }
                                                                                                                                        }
