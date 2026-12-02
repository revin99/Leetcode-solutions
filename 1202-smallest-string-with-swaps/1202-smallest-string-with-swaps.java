class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        StringBuilder ans = new StringBuilder(s);
        Map<Integer,List<Integer>> g = new HashMap<>();
        Map<Integer,Integer> fq = new HashMap<>();
        for(int i=0;i<pairs.size();i++)
        {
            int u = pairs.get(i).get(0);
            int v = pairs.get(i).get(1);
            g.computeIfAbsent(u, k-> new ArrayList<>()).add(v);
            g.computeIfAbsent(v, k-> new ArrayList<>()).add(u);
            fq.putIfAbsent(u,1);
            fq.putIfAbsent(v,1);
        }

        for(Map.Entry<Integer,Integer> entry: fq.entrySet())
        {
            int key = entry.getKey();
            int val = entry.getValue();
            if(val==0) continue;

            Queue<Integer> q = new ArrayDeque<>();
            List<Integer> tmp = new ArrayList<>();
            q.offer(key);
            while(!q.isEmpty())
            {
                int node = q.poll();
                if(fq.get(node)==0) continue;
                tmp.add(node);
                fq.put(node,0);
                for(int nbr: g.get(node))
                {
                    if(fq.get(nbr)==1){
                        q.offer(nbr);
                    }
                }
            }
            StringBuilder tmpst = new StringBuilder();
            for(int idx:tmp)
            {
                tmpst.append(s.charAt(idx));
            }

            char[] chars = tmpst.toString().toCharArray();
            Arrays.sort(chars);
            tmpst.replace(0,tmpst.length(),new String(chars));
            Collections.sort(tmp);

            for(int i=0;i<tmp.size();i++)
            {
                ans.setCharAt(tmp.get(i),tmpst.charAt(i));
            }
        }

        return ans.toString();
    }
}