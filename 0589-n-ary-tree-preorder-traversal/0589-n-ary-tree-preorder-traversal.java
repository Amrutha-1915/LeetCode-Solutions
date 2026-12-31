class Solution {
    public List<Integer> preorder(Node root) {
        List<Integer> l=new ArrayList<>();
        if(root==null){
            return l;
        }
        Stack<Node> s=new Stack<>();
        s.push(root);
        while(!s.isEmpty()){
            Node c=s.pop();
            l.add(c.val);
            for(int i=c.children.size()-1;i>=0;i--){
                s.push(c.children.get(i));
            }
        }
        return l;
    }
}