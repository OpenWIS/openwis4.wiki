GeoNetwork version 3.2.0 released
=========================


# Table of Contents  

 Chapter | node
-------- | ---
 [New features](#new-fetures) |
| |[1. WFS feature indexing](#1-wfs-feature-indexing-see-wfs-getfeature-harvesting)
| |[2. A new REST API](#2-a-new-rest-api-beta-is-available)
| | [3. User feedback form](#3-user-feedback-form)
| |[4. Editor / Associated resources](#4-editor--associated-resources-can-be-updated-without-the-advanced-view)
| |[5.Editor / Filter contact directory ](#5-editor--filter-contact-directory-with-facets)
| | [6. Editor / XML](#6-editor--xml-view-provides-code-editing-with-syntax-highlighting-and-more-)
| |[7. Directories](#7-directories-can-be-populated-from-catalog-content)
| | [8. Metadata import](#8-metadata-import-improved-import-by-url-import-multiple-files-at-once-better-error-reports)
| | [9. GeoServer version 2.9.0](#9-geoserver-updated-to-version-290)
| | [10. Added schema.org tags](#10-added-schemaorg-tags-for-better-indexing-by-search-engine)
| | [11. Angular upgrade ](#11-angular-upgrade-version)
[Removed features](#removed-features)|| 
___




> This release requires the use of Java 8

___
#New features

## 1. WFS indexing feature (see WFS [GetFeature Harvesting](http://geonetwork-opensource.org/manuals/trunk/eng/users/user-guide/harvesting/harvesting-wfs-features.html#getfeature-harvester))

Index the data to improve search and data visualization.
All datasets described in metadata records and accessible through a download services (ie WFS) can be analyzed to improve search and data visualisation.

This feature states:

Metadata can be present in the tables of a relational databases, which are commonly used by many organisations. Putting an OGC Web Feature Service (WFS) over a relational database will allow metadata to be extracted via standard query mechanisms. This harvesting type allows the user to specify a GetFeature query and map information from the features to fragments of metadata that can be linked or copied into a template to create metadata records.




![my geonetwork catalogue - my organization](./img/Core-GeoNetwork-v-3_2-new-fetures/1.png)

[Unstable java.lang.Exception: Failed to request Solr at URL http://localhost:8984/solr/catalog_srv/select?rows=1&q=id:%22http:%2F%2Fdata.fao.org%2Fmaps%2Fwfs%23GEONETWORK%5C:basins_296%22&wt=json.]


## 2. REST API (beta)
The documentation is available 
![restapi](./img/Core-GeoNetwork-v-3_2-new-fetures/2.png)


[RESt api ](http://localhost:8080/geonetwork/doc/api)
*requires system up and running



## 3. User feedback form

![geonetwork catalogue - userfeedback](./img/Core-GeoNetwork-v-3_2-new-fetures/3.png)

![userfeedbackbtn](./img/Core-GeoNetwork-v-3_2-new-fetures/4.png)

![userfeedback](./img/Core-GeoNetwork-v-3_2-new-fetures/5.png)


## 4. Editor / Associated resources can be updated without the advanced view


Better handle actions made in the main form with the associated resources.

Online source
Delete uploaded file should drop the file in the metadata folder
Protocol changes
Thumbnails
Delete an uploaded image

![edit_record](./img/Core-GeoNetwork-v-3_2-new-fetures/6.png)


## 5. Editor / Filter contact directory with facets

![pointofcontactfacet](./img/Core-GeoNetwork-v-3_2-new-fetures/7.png)


## 6. Editor / XML view provides code editing with syntax highlighting

![highligtedxmlcode](./img/Core-GeoNetwork-v-3_2-new-fetures/8.png)



## 7. Directories can be populated from catalog content


## 8. Metadata import improved (import by URL, import multiple files at once, better error reports)


![online resource link](./img/Core-GeoNetwork-v-3_2-new-fetures/9.png)

![upload file from url](./img/Core-GeoNetwork-v-3_2-new-fetures/10.png)

## 9. GeoServer updated to version 2.9.0

  Release Notes - GeoServer - [Version 2.9.0](http://geoserver.org/release/2.9.0/)
<h3>        Bug fixes :
</h3>
<ul>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-6146'>GEOS-6146</a>] -         Cleanup release data directory configuration
</li>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-7500'>GEOS-7500</a>] -         ImageMosaic creation/update very slow when database has many tables
</li>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-7513'>GEOS-7513</a>] -         Demo Request page testing
</li>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-7539'>GEOS-7539</a>] -         geoserver 2.9RC1 does not start with imagemap extension installed
</li>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-7544'>GEOS-7544</a>] -         Importer FileData use of Resource (rather than File)
</li>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-7549'>GEOS-7549</a>] -         XSS: Reflected Cross Site Script Vulnerability
</li>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-7554'>GEOS-7554</a>] -         GeoServer 2.9 may not start if native JAI is installed in the JDK/JRE
</li>
</ul>
<h3>        Improvement :
</h3>
<ul>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-4585'>GEOS-4585</a>] -         REST API for Module Status (alternative to more parsable status page)
</li>
<li>[<a href='https://osgeo-org.atlassian.net/browse/GEOS-7234'>GEOS-7234</a>] -         Update documentation about Java versions
</li>
</ul>


## 10. Added schema.org tags for better indexing by search engine


## 11. Angular upgrade version
Angular version upgrated from 1.3.4 to 1.5.2 <br/>See more [here](https://docs.angularjs.org/guide/migration)

# Removed features:
- ExtJS user interface removed
- Z39.50 server removed (SRU support still available)
- and more, see 
[issues](https://github.com/geonetwork/core-geonetwork/issues?q=is%3Aissue+milestone%3A3.2.0+is%3Aclosed) and
[pull requests](https://github.com/geonetwork/core-geonetwork/pulls?q=milestone%3A3.2.0+is%3Aclosed+is%3Apr) for full details.