# Arrays

## Overview

This project mirrors a subset of methods from the Java utility class, util.Arrays.

## Requirements

| Software                | Version   |
|:------------------------|:----------|
| Apache Maven            | >=3.9.9   |
| OpenJDK Development Kit | >=21.0.12 |

## Maven Commands

### Spotless

```shell
mvn spotless:apply
```

### Checkstyle

```shell
mvn checkstyle:check
```

### JUnit

```shell
mvn clean test
```

### JMH

```shell
mvn clean package
java \
--enable-preview \
--add-modules=jdk.incubator.vector \
-XX:+UnlockDiagnosticVMOptions \
-XX:DisableIntrinsic=_vectorizedHashCode \
-XX:DisableIntrinsic=_vectorizedMismatch \
-jar target/Arrays-1.0.0-SNAPSHOT.jar
```

### JavaDoc

```shell
mvn javadoc:javadoc
```

