class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {
      List<Integer> zeroLoss=new ArrayList<>(); 
List<Integer> oneLoss=new ArrayList<>(); 

      Map<Integer,Integer>map= new HashMap<>();
      for(int[] team: matches){
        map.put(team[0],map.getOrDefault(team[0],0)+ 0);
                map.put(team[1],map.getOrDefault(team[1],0)+ 1);

}

for(int i : map.keySet()){
    if(map.get(i)==0){
        zeroLoss.add(i);
    }
    else if(map.get(i)==1){
        oneLoss.add(i);
    }
}
Collections.sort(zeroLoss);
Collections.sort(oneLoss);
return Arrays.asList(zeroLoss,oneLoss);


    }
}
