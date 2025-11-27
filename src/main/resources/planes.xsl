<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="xml" indent="yes"/>

    <xsl:key name="planesByType" match="Plane" use="Chars/Type"/>

    <xsl:template match="/MilitaryAircraft">
        <AircraftByTypes>
            <xsl:for-each select="Plane[generate-id() = generate-id(key('planesByType', Chars/Type)[1])]">

                <Group>
                    <xsl:attribute name="category">
                        <xsl:value-of select="Chars/Type"/>
                    </xsl:attribute>

                    <xsl:for-each select="key('planesByType', Chars/Type)">
                        <AircraftSummary>
                            <Model><xsl:value-of select="Model"/></Model>
                            <Price><xsl:value-of select="Price"/></Price>
                        </AircraftSummary>
                    </xsl:for-each>
                </Group>
            </xsl:for-each>
        </AircraftByTypes>
    </xsl:template>

</xsl:stylesheet>