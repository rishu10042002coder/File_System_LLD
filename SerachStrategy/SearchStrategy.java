package SerachStrategy;

import FileSystemNodeComposite.Composite.File;
import FileSystemNodeComposite.Composite.Folder;
import FileSystemNodeComposite.FileSystemNode;
import FilterChain.*;

import java.util.List;
import java.util.Map;

public abstract class SearchStrategy {
    protected FilterChain filterChain;
    public SearchStrategy() {
        this.filterChain = new FilterChain();
    }
    public void addFilter(Filter filter){
        filterChain.addFilter(filter);
    }
    public abstract List<FileSystemNode> search(Folder root, Map<String,Object> params);
}
