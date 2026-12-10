# Build and install the Microsoft GSL library

DESCRIPTION = "Microsoft Guidelines Support Library (GSL)"
AUTHOR = "Microsoft Corporation"
HOMEPAGE = "https://github.com/microsoft/GSL"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=363055e71e77071107ba2bb9a54bd9a7"

# We snap to public-preview-pnp for the latest and greates pnp changes.
SRC_URI = "git://github.com/microsoft/GSL.git;protocol=https;branch=main"

# tag v2.0.0
SRCREV = "1995e86d1ad70519465374fb4876c6ef7c9f8c61"


inherit cmake

EXTRA_OECMAKE += "-DGSL_TEST=OFF"
# v2.0.0 says cmake_minimum_required(VERSION 3.1.3), which CMake 4 refuses.
# The build itself works with the 3.5 policies.
EXTRA_OECMAKE += "-DCMAKE_POLICY_VERSION_MINIMUM=3.5"
