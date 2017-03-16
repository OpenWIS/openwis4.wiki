
# 1 Introduction
This document explains the procedure of deploying OpenWIS® v4 as a standalone application. The installation method was was ported from an existing Vagrant VM installation, so some references of that name still exist.

### Dependencies

This approach has been tested with the following versions:

- [Core GeoNetwork  version 3.2.1](https://github.com/geonetwork/core-geonetwork/tree/3.2.1)
- [OpenWIS version 3.14.8](https://github.com/OpenWIS/openwis/tree/release/openwis-3.14.8)
- [OpenWIS version 4](https://github.com/OpenWIS/openwis4/tree/develop)
- Build with JDK 1.8.0_121
- Apache Maven 3: version 3.2.1

OS version :
```
Red Hat Enterprise Linux Server release 7.3 (Maipo)
```

# 2 Pre-Requisites

### Workspace directory

The following artifact sources should be checked-out in the **${workspace}** directory:
* Core GeoNetwork 
* OpenWIS v3
* OpenWIS v4 

All the artifacts above must have been built locally (using their individual instructions) before proceeding further.	
	
## System preparation

Install and update all necessary packages


### Java version
	> Note: Currently the OpenWIS v4 build is done using Java8 in contrast with OpenWIS v3 build that uses Java7.
	
As user
	
	cd ~
	vi .bash_profile

Comment out the  Java8 setting(used at build) and add add Java7 entry:
	
	#export JAVA_HOME=/usr/lib/jvm/jre-1.8.0
	export JAVA_HOME=/usr/lib/jvm/jre-1.7.0

Save, exit and execute:
	
	source .bash_profile
  
 Verify :

```
[openwis@openwis ~]$ echo $JAVA_HOME
/usr/lib/jvm/jre-1.7.0

```	

## Required packages installation

As root :

Install epel package:

	rpm -ivh  https://dl.fedoraproject.org/pub/epel/epel-release-latest-7.noarch.rpm

Install Ruby:

	sudo yum install ruby

Install Puppet:

	rpm -ivh http://yum.puppetlabs.com/puppetlabs-release-el-7.noarch.rpm

Update OS

	yum -y update

Create necessary folder	
	
	mkdir /home/vagrant/

Edit limits.conf
	
	vi /etc/security/limits.conf
  
Add :
 
*                soft    stack           unlimited
*                hard    stack           unlimited


***


**Reboot OS**

***


## Puppet installation

	Install puppet-server

As root :

	rpm -ivh http://yum.puppetlabs.com/puppetlabs-release-el-7.noarch.rpm

	yum install puppet-server

	puppet resource package puppet-server ensure=latest
 
 
## Configure puppet

Edit puppet.conf

	vi /etc/puppet/puppet.conf

Where at section main: 
 Define the default name of the certificate that puppet uses:
```
  [main]

    certname = puppet 
```
 Configure to parse variables after compilation:
 ```
    parser = future
 ```
 Define following global variables (with absolute path):

 ```
    environmentpath = ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/ 
    default_manifest = ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/manifests/
    hiera_config = ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/hiera.yaml
 ```

At the section agent add server's Host-name
 ```
[agent]
       server={Your server host-name}
 ```

After editing, the **puppet.conf** file should look like this:
 ```
[main]
    # The Puppet log directory.
    # The default value is '$vardir/log'.
    logdir = /var/log/puppet

    # Where Puppet PID files are kept.
    # The default value is '$vardir/run'.
    rundir = /var/run/puppet

    # Where SSL certificates are kept.
    # The default value is '$confdir/ssl'.
    ssldir = $vardir/ssl

# settings
    certname = puppet
    parser = future

#openwis pp settings:
	environmentpath = ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/ 
	default_manifest = ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/manifests/
	hiera_config =  ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/hiera.yaml

[master]
        # These are needed when the puppetmaster is run by passenger
        # and can safely be removed if webrick is used.
        #ssl_client_header = SSL_CLIENT_S_DN
        #ssl_client_verify_header = SSL_CLIENT_VERIFY

[agent]
    # The file in which puppetd stores a list of the classes
    # associated with the retrieved configuratiion.  Can be loaded in
    # the separate ``puppet`` executable using the ``--loadclasses``
    # option.
    # The default value is '$confdir/classes.txt'.
    classfile = $vardir/classes.txt

    # Where puppetd caches the local configuration.  An
    # extension indicating the cache format is added automatically.
    # The default value is '$confdir/localconfig'.
    localconfig = $vardir/localconfig

#agent
    server=openwis-test.eurodyn.com

```

###  Edit hiera.yaml
 

    vi ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/hiera.yaml
 

Edit hiera.yaml, set datadir parameter to point at:


`${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/hiera/`


Where file common.yaml is located,
like example:
```
---
:backends:
  - yaml

:hierarchy:
  - "common"

:yaml:
  :datadir: '${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/hiera/'

```


###  Edit common.yaml

As user:

Replace all .ear file paths with the correct ones:
ex:
```
$ find ~ -name openwis-management-service.ear
${workspace}/openwis/openwis-management/openwis-management-service/openwis-management-service-ear/target/openwis-management-service.ear

```

Replace all hostname values `ow4dev`  with  your server's hostname.


After editing, the file **common.yaml** should look like:
```
---
openwis::touch_files_dir: /home/vagrant/touchfiles

# Source artifacts for "local" deployment
openwis::data_services::source_managementservice_ear:$ {workspace}/openwis/openwis-management/openwis-management-service/openwis-management-service-ear/target/openwis-management-service.ear
openwis::data_services::source_dataservice_ear:     ${workspace}/openwis/openwis-dataservice/openwis-dataservice-server/openwis-dataservice-server-ear/target/openwis-dataservice.ear
openwis::portal::source_portal_war:            ${workspace}/openwis4/openwis-war/target/geonetwork.war
openwis::staging_post::source_staging_post_war:    ${workspace}/openwis/openwis-stagingpost/target/stagingPost.war


# Source artifacts for "remote" deployment
#openwis::data_services::source_config_module:         http://repository-openwis-association.forge.cloudbees.com/openwis/3.14.5/openwis-dataservice-config-module.zip
#openwis::data_services::source_managementservice_ear: http://repository-openwis-association.forge.cloudbees.com/openwis/3.14.5/openwis-management-service.ear

#openwis::data_services::source_dataservice_ear:       http://repository-openwis-association.forge.cloudbees.com/openwis/3.14.5/openwis-dataservice.ear
#openwis::portal::source_portal_war: https://sourceforge.net/projects/geonetwork/files/GeoNetwork_opensource/v3.0.4/geonetwork.war/download
#openwis::staging_post::source_staging_post_war:       http://repository-openwis-association.forge.cloudbees.com/openwis/3.14.5/stagingPost.war

# PostgreSQL JDBC driver
openwis::data_services::source_jdbc_driver_jar: http://repository-openwis-association.forge.cloudbees.com/private/binaries/postgresql-9.2-1004.jdbc41.jar

# Server host names
openwis::db_server_host_name:           openwis-test.eurodyn.com
openwis::data_server_host_name:         openwis-test.eurodyn.com
openwis::portal_server_host_name:       openwis-test.eurodyn.com
openwis::staging_post_server_host_name: openwis-test.eurodyn.com

```


Create production folder:

    mkdir ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/production
     
 Go to newly created folder production and create and edit file environment.conf :

    cd ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/production/environment.conf
     >environment.conf
 
Edit environment.conf, define module path variable:
 
    modulepath = ${workspace}/openwis4/openwis-deployment/provisioning/puppet/modules


 
### Install puppet stdlib

As user execute:

	puppet module install puppetlabs-stdlib --version 4.15.0


> Verify that the created folder **stdlib** was placed at the same folder with a folder **openwis**
```
ll ${workspace}/openwis4/openwis-deployment/provisioning/puppet/modules/
```
The output should be something like :
``` 
drwxrwxr-x 5 openwis openwis   50 Mar 15 12:57 openwis
drwxr-xr-x 7 openwis openwis 4096 Jan 20 15:14 stdlib
```

# 3 Deploy

 
## Execute puppet 

As root:
  
First execute vagrant.pp
```
puppet apply ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/manifests/vagrant.pp --environment=production --modulepath=${workspace}/openwis4/openwis-deployment/provisioning/puppet/modules/
 
```
>Notice: this command may executed within few seconds
 

Then execute openwis.pp

``` 
puppet apply ${workspace}/openwis4/openwis-deployment/vagrant-allinone/provisioning/manifests/openwis.pp --environment=production --modulepath=${workspace}/openwis4/openwis-deployment/provisioning/puppet/modules/

```

>Notice: This command may executed within few minutes. If it fails please look at the outputted error details

 
***

# Verify deployment

As user execute:

    ls /home/vagrant/touchfiles

It must contain the following files:

* data-service-deployed  
* db-initialised  
* jboss-configured  
* management-service-deployed

# Access application

Open a browser and enter:

`{Your server hostname }/geonetwork/`

For example :

`http://openwis-test.eurodyn.com/geonetwork/`
