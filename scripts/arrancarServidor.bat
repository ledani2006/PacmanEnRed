cd ../
if not exist "bin" mkdir "bin"
dir /s /b src\*.java > sources.txt
javac -cp "bin;Dependencias/*" -d bin @sources.txt
del sources.txt
java -cp "bin;Dependencias/*" Servidor.Servidor
cd ./scripts
