package FilterChain.ConcreteFilter;

import FileSystemNodeComposite.FileSystemNode;
import FilterChain.Filter;

import java.util.Map;

public class MaxSizeFilter implements Filter {
    public boolean filter(FileSystemNode node, Map<String,Object> params){
        if(params.containsKey("maxSize")){
            Double maxSize = (Double)params.get("maxSize");
            return node.getSize() <= maxSize;
        }
        else{
            return true;
        }
    }
}
