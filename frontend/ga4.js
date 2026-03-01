const { BetaAnalyticsDataClient } = require('@google-analytics/data');

const client = new BetaAnalyticsDataClient({
  keyFilename: 'service-account.json'
});

const response = await client.runReport({
  property: 'properties/XXXXXXXX',
  dateRanges: [{ startDate: '7daysAgo', endDate: 'today' }],
  dimensions: [{ name: 'eventName' }],
  metrics: [{ name: 'eventCount' }]
});

console.log(response);
