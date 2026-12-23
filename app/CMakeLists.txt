cmake_minimum_required(VERSION 3.18.1)
add_library(native-lib SHARED src/main/cpp/native-lib.cpp)

target_link_options(native-lib PRIVATE
    "-Wl,-z,max-page-size=16384"
    "-Wl,-z,common-page-size=16384"
)
