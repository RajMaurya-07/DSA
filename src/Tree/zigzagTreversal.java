package Tree;
import java.util.*;

public class zigzagTreversal {
    public List<List<Integer>> zigzag(TreeNode node){
        List<List<Integer>> jawab= new ArrayList<>();
        if(node ==null){
            return jawab;
        }
        boolean rightToLeft=false;
        Queue<TreeNode> q= new LinkedList<>();
        q.offer(node);
        while(!q.isEmpty()){
            List<Integer> list = new ArrayList<>();
            int size= q.size();
            for(int i=0; i<size; i++){
                TreeNode curr= q.poll();
                if(rightToLeft){
                    list.addFirst(curr.val);
                }else{
                    list.addLast(curr.val);
                }

                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }


            }
            rightToLeft = !(rightToLeft);
            jawab.add(list);
        }
        return jawab;
    }
}
