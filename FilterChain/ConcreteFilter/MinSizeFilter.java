package FilterChain.ConcreteFilter;

import FileSystemNodeComposite.FileSystemNode;
import FilterChain.Filter;

import java.util.Map;

public class MinSizeFilter implements Filter {
    @Override
    public boolean filter(FileSystemNode node, Map<String,Object> params){
        if(params.containsKey("minSize")){
            Double minSize = (Double)params.get("minSize");
            return node.getSize() >= minSize;
        }
        else{
            return true;
        }
    }
}
