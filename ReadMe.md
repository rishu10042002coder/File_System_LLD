This Repo Covers LLD of File System

Requirements:

1. User should be able to create file and folder
2. User should be able to search file and folders with name
3. User should be able to filter files depending on different things like name should match rishu and size should be 
   greater than 50kb
4. Support operations like pwd, mkdir, cd and cd..
5. Different filtering techniques like filter with combination of name and size

Design Pattern Choices

1. Composite design Pattern for file System
2. Strategy design pattern for different strategies
3. Chain of Responsibility Design patter for filtering
4. Singleton for FileSystem itself


Sample Output for the Code in demo File
I Live in Bengaluru
Hello I am Prince
/
Prince
Prince.txt
Rishu
Address.txt
Rishu.txt
Qualifications
EarlyEducation
/Rishu/
/Rishu/Qualifications/
/Rishu/
2 Files found!!
Rishu
Rishu.txt

Process finished with exit code 0




