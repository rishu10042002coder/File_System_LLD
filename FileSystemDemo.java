import SerachStrategy.Concrete.NameAndSizeFilterStrategy;

import java.util.HashMap;
import java.util.Map;

public class FileSystemDemo {
    public static void main(String[] args){
        FileSystem fileSystem = FileSystem.getInstance();
        fileSystem.mkdir("/Rishu");
        fileSystem.mkdir("/Prince");
        fileSystem.addFile("/Rishu/Rishu.txt","Hello I am Rishu");
        fileSystem.addFile("/Prince/Prince.txt","Hello I am Prince");
        fileSystem.addFile("/Rishu/Address.txt","I Live in Bengaluru");
        fileSystem.mkdir("/Rishu/Qualifications");
        fileSystem.mkdir("/Rishu/Qualifications/EarlyEducation");
        fileSystem.readFile("/Rishu/Address.txt");
        fileSystem.readFile("/Prince/Prince.txt");
        fileSystem.print();

        fileSystem.cd("Rishu");
        fileSystem.pwd();
        fileSystem.cd("Qualifications");
        fileSystem.pwd();
        fileSystem.cdBack();
        fileSystem.pwd();

        Map<String,Object> params = new HashMap<>();
        params.put("name","Rishu");
        params.put("minSize",16.0);

        fileSystem.filter(params, new NameAndSizeFilterStrategy());
    }
}
