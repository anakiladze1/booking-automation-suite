//import com.microsoft.playwright.*;
//import org.testng.annotations.*;
//
//public class BookingMockTests extends Base {
//
//    @Test
//    public void testEmptyHotelList() {
//        page.route("https://www.booking.com/dml/graphql?ss=Tbilisi&ssne=Tbilisi&ssne_untouched=Tbilisi&label=gen173nr-1FCAEoggI46AdIM1gEaFKIAQGYATG4ARfIAQzYAQHoAQH4AQKIAgGoAgO4AoXa9sEGwAIB0gIkYTliZTNmYjgtZDljZC00YTYxLWFmYzYtZDJhZDVlYmU1Njc32AIF4AIB&sid=e30d4396ed384a9420f42e1acc395eff&aid=304142&lang=en-us&sb=1&src_elem=sb&src=searchresults&dest_id=900047975&dest_type=city&checkin=2025-06-10&checkout=2025-06-15&group_adults=2&no_rooms=1&group_children=0", route -> {
//            route.fulfill(new Route.FulfillOptions()
//                    .setStatus(200)
//                    .setContentType("application/json")
//                    .setBody("{\n" +
//                            "    \"data\": {\n" +
//                            "        \"recommendationPlatform\": {\n" +
//                            "            \"__typename\": \"RecommendationPlatformQueries\",\n" +
//                            "            \"destinationCards\": {\n" +
//                            "                \"finalBookingWindow\": {\n" +
//                            "                    \"lengthOfStay\": 5,\n" +
//                            "                    \"isNextWeekend\": false,\n" +
//                            "                    \"checkoutDate\": \"2025-06-15\",\n" +
//                            "                    \"__typename\": \"FinalBookingWindow\",\n" +
//                            "                    \"checkinDate\": \"2025-06-10\"\n" +
//                            "                },\n" +
//                            "                \"recommendations\": {\n" +
//                            "                    \"__typename\": \"Recommendations\",\n" +
//                            "                    \"cards\": []\n" +
//                            "                },\n" +
//                            "                \"__typename\": \"DestinationCardsOutput\"\n" +
//                            "            }\n" +
//                            "        }\n" +
//                            "    }\n" +
//                            "}"));
//        });
////         \"cards\": []\n" აქ კი წერია რომ შემოთავაზებები არაა, მაგრამ ვერ ავამუშავე. რისი ბრალია ვერ მივხვდი
//
//        steps.inputPlace()
//                .selectDates()
//                .selectGuestsAmount()
//                .clickSearch();
//
//    }
//
//
//    @Test
//    public void testSlowResponse() {
//
//        page.route("", route -> {
//            try {
//                Thread.sleep(5000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            route.resume();
//        });
//
//
//    }
//
//    @Test
//    public void test500Error() {
//        page.route("", route -> {
//            route.fulfill(new Route.FulfillOptions()
//                    .setStatus(500)
//                    .setBody(""));
//        });
//
//    }
//
//}
