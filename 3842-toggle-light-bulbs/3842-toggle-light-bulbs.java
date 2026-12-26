class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer> ans=new ArrayList<>();
        int n=bulbs.size();
        int i=0;
        while(i<n){
            int j=i;
            while(j<n && bulbs.get(i).equals(bulbs.get(j))){
                j++;
            }
            int count=j-i;
            if(count%2!=0){
                ans.add(bulbs.get(i));
            }
            i=j;
        }
        return ans;
    }
}