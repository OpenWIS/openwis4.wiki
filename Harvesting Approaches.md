# Harvesting from local & remote sources

## Real-time harvesting from remote sources
**Setup a new OAI-PMH source in OpenWIS:**

![](./img/harvesting_approaches/My_GeoNetwork_catalogue_-_My_organization.png)

**Specify the details of the data source:**

![](./img/harvesting_approaches/My_GeoNetwork_catalogue_-_My_organization_2.png)

**Start harvesting:**
![](./img/harvesting_approaches/My_GeoNetwork_catalogue_-_My_organization_3.png)
![](./img/harvesting_approaches/My_GeoNetwork_catalogue_-_My_organization_4.png)

## Harvesting from local sources with prefetched data
When indexing large GISCs real-time fetching and harvesting may take a long time as tens of thousands of HTTP calls need to be executed and then each result to be sequentially indexed. In our tests, real-time indexing of large datasets such as WIS-GISC-BEIJING (~70K records) took approximately 19 hours. An alternative approach would be to fetch the XML data of the dataset outside of OpenWIS using a high-performance, parallel OAI-PMH harvester and then index the downloaded data in OpenWIS as a local data source. This section provides details in how to setup such an approach.
 
### jOAI - Harvesting outside of OpenWIS
To harvest OAI-PMH we have used the [jOAI](http://www.dlese.org/oai/) tool:
> jOAI is a Java-based OAI software that supports the Open Archives Initiative Protocol for Metadata Harvesting (OAI-PMH), version 2.0. The protocol establishes methods for sharing individual metadata files that are XML documents. The software contains a data provider that makes XML metadata files available to others and a data harvester that can get XML metadata files from others.

jOAI comes as a Web Application and can be dowloaded from [SourceForge](https://sourceforge.net/projects/dlsciences/files/jOAI%20-%20OAI%20Provider_Harvester/v3.1.1.4/joai_v3.1.1.4.zip/download). To deploy jOAI you may use any servlet container such as Tomcat, that can be downloaded from [Apache](http://tomcat.apache.org/download-80.cgi).

* Uncompress the downloaded version of Tomcat and start it up from `./bin/startup`.
* Uncompress jOAI and extract the `oai.war` file.
* Copy the `oai.war` into Tomcat's `webapps` folder.

You can now access the jOAI application under: [http://localhost:8080/oai](http://localhost:8080/oai).

#### Setting up a harvester
**Go to the _Harvester > Setup and Status_ option:**

![](./img/harvesting_approaches/jOAI_1.png)

**Click on _Add new harvest_:**

![](./img/harvesting_approaches/jOAI_2.png)

**Specify the details of the new harvester and click on _Save_:**

![](./img/harvesting_approaches/jOAI_3.png)

#### Running a harvester
**To start harvesting records from a previously setup harvester go to the _Harvester > Setup and Status_ as above, find the harvester you specified, and click on _Manually Harvest > All_ button:**

![](./img/harvesting_approaches/jOAI_4.png)

**:information_source: _You can alternatively click on the New button to obtain only changed/added records, however this is an optional functionality of OAI-PMH that not all providers support._**

Once the harvester has started, you will see the following message:

![](./img/harvesting_approaches/jOAI_5.png)

**Clicking on the _view the harvest status report for this harvest_ link you can observe the harvesting progress:**

![](./img/harvesting_approaches/jOAI_6.png)

**Once harvesting is completed you can see the results of the harvesting process as well as an indication of the total number of records harvested:**

![](./img/harvesting_approaches/jOAI_7.png)

**An the resulting files in your filesystem:**

![](./img/harvesting_approaches/jOAI_8.png)

#### Scheduling of harvesting jobs
**jOAI allows you to setup schedules on which harvesters are automatically executed. This is setup on a per-harvester level by enabling the _Harvest automatically at regular intervals_ option:**

![](./img/harvesting_approaches/jOAI_9.png)

### Configuring OpenWIS to harvest records fetched by jOAI
**Setup a directory-based harvester:**

![](./img/harvesting_approaches/CGN_local_1.png)

**Configure the local harvester:**

![](./img/harvesting_approaches/CGN_local_2.png)

**Execute the harvester as above:**

![](./img/harvesting_approaches/CGN_local_3.png)

**OpenWIS will now harvest your records from the local filesystem:**

![](./img/harvesting_approaches/CGN_local_4.png)