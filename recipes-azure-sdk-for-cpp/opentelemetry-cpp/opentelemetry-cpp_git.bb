DESCRIPTION = "Opentelemetry"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI = "git://github.com/open-telemetry/opentelemetry-cpp.git;protocol=https;branch=main"

SRCREV = "4bd64c9a336fd438d6c4c9dad2e6b61b0585311f"
PV = "1.0+git"


DEPENDS = "gtest googlebenchmark"

inherit cmake


# This revision says cmake_minimum_required(VERSION 3.1), which CMake 4
# refuses. The build itself works with the 3.5 policies.
EXTRA_OECMAKE += "-DCMAKE_POLICY_VERSION_MINIMUM=3.5"
