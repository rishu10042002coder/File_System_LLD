package FilterChain;

import FileSystemNodeComposite.FileSystemNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FilterChain {
    private List<Filter> filters;
    public FilterChain() {
        this.filters = new ArrayList<Filter>();

    }
    public void addFilter(Filter filter) {
        this.filters.add(filter);
    }
    public void removeFilter(Filter filter) {
        this.filters.remove(filter);
    }
    public boolean filter(FileSystemNode node, Map<String,Object> params) {
        boolean valid = true;
        for (Filter filter : this.filters) {
            if(!filter.filter(node, params)) {
                valid = false;
                break;
            }
        }
        return valid;
    }

}
