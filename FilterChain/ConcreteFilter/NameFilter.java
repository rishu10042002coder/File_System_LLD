package FilterChain.ConcreteFilter;

import FileSystemNodeComposite.FileSystemNode;
import FilterChain.Filter;

import java.util.Map;

public class NameFilter implements Filter {

    @Override
    public boolean filter(FileSystemNode node, Map<String,Object> params){
        if(params.containsKey("name")){
            String nameRegex = params.get("name").toString();
            return node.getName().matches(".*" + nameRegex + ".*");
        }
        else{
            return true;
        }
    }
}
