package DisjointSet;
import java.util.*;

class DisjointSetClass{
  List<Integer> rank = new ArrayList<>();
  List<Integer> parent = new ArrayList<>();

  public DisjointSetClass(int n){
    for(int i = 0; i<=n; i++){
      rank.add(0);
      parent.add(i);
    }
  }

  public int findUPar(int node){
    if(node == parent.get(node)){
      return node;
    }

    parent.set(node, findUPar(parent.get(node)));

    return parent.get(node);
  }

  public void UnionByRank(int u, int v){
    int pu = findUPar(u);
    int pv = findUPar(v);

    if(pu == pv) return;

    int r_pu = rank.get(pu);
    int r_pv = rank.get(pv);

    if(r_pu < r_pv){
      parent.set(pu, pv);
    }else if(r_pu > r_pv){
      parent.set(pv, pu);
    }else{
      parent.set(pu, pv);
      rank.set(pu, r_pu+1);
    }

  }
}

public class DisjointSet {
  public static void main(String[] args){
    DisjointSetClass ds = new DisjointSetClass(7);
    ds.UnionByRank(1, 2);
    ds.UnionByRank(2, 3);
    ds.UnionByRank(4, 5);
    ds.UnionByRank(6, 7);
    ds.UnionByRank(5, 6);

    if(ds.findUPar(4) == ds.findUPar(7)){
      System.out.println("same");
    }

  }
}
