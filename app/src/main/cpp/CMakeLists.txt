cmake_minimum_required(VERSION 3.22)
project(elden_launcher_jni CXX)

add_library(elden_launcher_jni SHARED elden_launcher_jni.cpp)

find_library(log-lib log)
find_library(android-lib android)

target_link_libraries(elden_launcher_jni
    ${log-lib}
    ${android-lib}
)
