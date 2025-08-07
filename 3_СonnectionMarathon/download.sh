#!/usr/bin/env bash

curl -L -s https://github.com/MarathonLabs/marathon/releases/download/0.8.1/marathon-0.8.1.zip > marathon.zip
unzip -q marathon.zip

echo 'export PATH=$PATH:'$(pwd)/marathon-0.8.1/bin >> ~/.bashrc
source ~/.bashrc

