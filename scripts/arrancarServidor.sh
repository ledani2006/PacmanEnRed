#!/bin/bash
cd ../
if [ ! -d "bin" ]; then
  mkdir "bin"
fi
javac -cp "bin:Dependencias/*" -d bin $(find src -name "*.java")
java -cp "bin:Dependencias/*" Servidor.Servidor
