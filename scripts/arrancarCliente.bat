cd ../
if [ ! -d "bin" ]; then
  mkdir "bin"
fi
dir /s /b src\*.java > sources.txt
javac -cp "bin;Dependencias/*" -d bin @sources.txt
del sources.txt
java -cp "bin;Dependencias/*" Cliente.Cliente
cd ./scripts
