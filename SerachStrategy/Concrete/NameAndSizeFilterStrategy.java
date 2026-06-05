package SerachStrategy.Concrete;

import FileSystemNodeComposite.Composite.File;
import FileSystemNodeComposite.Composite.Folder;
import FileSystemNodeComposite.FileSystemNode;
import FilterChain.ConcreteFilter.MaxSizeFilter;
import FilterChain.ConcreteFilter.MinSizeFilter;
import FilterChain.ConcreteFilter.NameFilter;
import SerachStrategy.SearchStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NameAndSizeFilterStrategy extends SearchStrategy {


    public NameAndSizeFilterStrategy() {
        super();
        addFilter(new NameFilter());
        addFilter(new MinSizeFilter());
        addFilter(new MaxSizeFilter());
    }
    @Override
    public List<FileSystemNode> search(Folder root, Map<String,Object> params){
        List<FileSystemNode> result = new ArrayList<FileSystemNode>();
        filterRecursive(root,params,result);
        return result;
    }

    private void filterRecursive(Folder root, Map<String, Object> params, List<FileSystemNode> result) {

        if(filterChain.filter(root,params)){
            result.add(root);
        }
        for(FileSystemNode node : root.getChildren().values()){
            if(node instanceof Folder){
                filterRecursive((Folder)node,params,result);
            }
            else if(filterChain.filter(node,params)){
                result.add(node);
            }
        }
    }
}
