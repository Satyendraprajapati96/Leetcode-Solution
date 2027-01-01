class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> count=new HashMap<>();
        for(int num:nums1){
            count.put(num, count.getOrDefault(num,0)+1);
        }
        List<Integer> result=new ArrayList<>();
        for(int num:nums2){
            if(count.getOrDefault(num,0)>0){
                result.add(num);
                count.put(num,count.getOrDefault(num,0)-1);
            }
        }
        int[] res= new int[result.size()];
        for(int i=0;i<result.size();i++){
            res[i]= result.get(i);
        }
        return res;
    }
}