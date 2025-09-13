Feature: AOL related Advertisement

Scenario: Verify AOL related advertisement is present

Given Get the driver from ADLinkSD
When Webpage refreshed Advestisement displayed
Then Verify AOL related Advertisement is present