use tour_booking;

-- drop database tour_booking;

show tables;
-- 15 tables 
desc users;
desc destinations;
desc hotels;
desc package_hotels;
desc package_images;
desc package_itinerary;
desc tour_packages;
desc ai_queries;
desc bookings;
desc contact_messages;
desc notifications;
desc payments;
desc reviews;
desc travellers;
desc wishlist;

alter table destinations modify destination_name varchar(255) not null;
alter table package_images modify image_url varchar(255) not null;
alter table package_itinerary modify day_no int not null;
alter table bookings modify booking_no varchar(50) unique not null;
ALTER TABLE payments MODIFY COLUMN payment_mode ENUM('UPI','CARD','NET_BANKING','CASH');
ALTER TABLE ai_queries MODIFY ai_response LONGTEXT;
ALTER TABLE ai_queries MODIFY query_text LONGTEXT;

select * from users;
select * from destinations;
select * from tour_packages;
select * from package_images;
select * from package_itinerary;
select * from bookings;
select * from travellers;
select * from reviews;

select email,user_role
from users;
SELECT payment_mode
FROM payments;

INSERT INTO destinations
(created_on,is_active,last_updated,destination_name,country,state,city,description,best_season)
VALUES

(NOW(),1,NOW(),
'Goa',
'India',
'Goa',
'Panaji',
'Beautiful beaches and nightlife',
'November-February'),

(NOW(),1,NOW(),
'Manali',
'India',
'Himachal Pradesh',
'Manali',
'Hill station with snow activities',
'October-March'),

(NOW(),1,NOW(),
'Kashmir',
'India',
'Jammu & Kashmir',
'Srinagar',
'Paradise on earth',
'April-October'),

(NOW(),1,NOW(),
'Dubai',
'UAE',
'Dubai',
'Dubai',
'Luxury shopping and skyscrapers',
'November-March'),

(NOW(),1,NOW(),
'Bangkok',
'Thailand',
'Bangkok',
'Bangkok',
'Nightlife and temples',
'November-February');
INSERT INTO hotels
(created_on,is_active,last_updated,hotel_name,location,description,rating)
VALUES

(NOW(),1,NOW(),
'Goa Beach Resort',
'Goa',
'Luxury beach resort',
4.7),

(NOW(),1,NOW(),
'Manali Heights',
'Manali',
'Mountain view hotel',
4.5),

(NOW(),1,NOW(),
'Kashmir Palace',
'Srinagar',
'Lake view premium stay',
4.8),

(NOW(),1,NOW(),
'Dubai Grand Hotel',
'Dubai',
'Luxury city hotel',
4.9),

(NOW(),1,NOW(),
'Bangkok Plaza',
'Bangkok',
'Premium city center hotel',
4.6);

INSERT INTO tour_packages
(
created_on,
is_active,
last_updated,
available_seats,
description,
duration_days,
end_date,
package_name,
price,
start_date,
status,
total_seats,
destination_id,
planner_id
)
VALUES

(
NOW(),1,NOW(),
30,
'5 Days Goa Beach Tour',
5,
'2026-12-15',
'Goa Explorer',
15000,
'2026-12-10',
'APPROVED',
30,
1,
2
),

(
NOW(),1,NOW(),
25,
'Snow Adventure Package',
6,
'2026-11-18',
'Manali Snow Special',
18000,
'2026-11-12',
'APPROVED',
25,
2,
2
),

(
NOW(),1,NOW(),
20,
'Heavenly Kashmir Tour',
7,
'2026-10-22',
'Kashmir Paradise',
25000,
'2026-10-15',
'APPROVED',
20,
3,
2
),

(
NOW(),1,NOW(),
15,
'Luxury Dubai Experience',
5,
'2026-09-10',
'Dubai Luxury Tour',
55000,
'2026-09-05',
'PENDING_APPROVAL',
15,
4,
2
),

(
NOW(),1,NOW(),
20,
'Thailand Budget Package',
6,
'2026-08-25',
'Bangkok Discovery',
35000,
'2026-08-19',
'REJECTED',
20,
5,
2
);

INSERT INTO package_images
(created_on,is_active,last_updated,image_url,tour_package_id)
VALUES

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1512343879784-a960bf40e7f2',
1),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1507525428034-b723cf961d3e',
1),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1626621341517-bbf3d9990a23',
2),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1605640840605-14ac1855827b',
2),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1598091383021-15ddea10925d',
3),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1581793745862-99fde7fa73d2',
3),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1512453979798-5ea266f8880c',
4),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1526495124232-a04e1849168c',
4),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1508009603885-50cf7c579365',
5),

(NOW(),1,NOW(),
'https://images.unsplash.com/photo-1552465011-b4e21bf6e79a',
5);

INSERT INTO package_itinerary
(created_on,is_active,last_updated,day_no,title,description,tour_package_id)
VALUES

(NOW(),1,NOW(),1,
'Arrival In Goa',
'Airport pickup and hotel check-in',
1),

(NOW(),1,NOW(),2,
'North Goa Tour',
'Visit Baga Beach, Calangute and Fort Aguada',
1),

(NOW(),1,NOW(),3,
'Water Sports',
'Parasailing, Jet Ski and Banana Ride',
1),

(NOW(),1,NOW(),4,
'South Goa Tour',
'Visit temples and beaches',
1),

(NOW(),1,NOW(),5,
'Departure',
'Checkout and airport drop',
1);

INSERT INTO package_itinerary
(created_on,is_active,last_updated,day_no,title,description,tour_package_id)
VALUES

(NOW(),1,NOW(),1,
'Arrival Manali',
'Hotel check-in and local market visit',
2),

(NOW(),1,NOW(),2,
'Solang Valley',
'Snow adventure activities',
2),

(NOW(),1,NOW(),3,
'Rohtang Pass',
'Sightseeing and photography',
2),

(NOW(),1,NOW(),4,
'Hadimba Temple',
'Local sightseeing',
2),

(NOW(),1,NOW(),5,
'Shopping',
'Local handicraft shopping',
2),

(NOW(),1,NOW(),6,
'Departure',
'Checkout and departure',
2);

INSERT INTO package_itinerary
(created_on,is_active,last_updated,day_no,title,description,tour_package_id)
VALUES

(NOW(),1,NOW(),1,
'Srinagar Arrival',
'Houseboat stay',
3),

(NOW(),1,NOW(),2,
'Dal Lake',
'Shikara ride',
3),

(NOW(),1,NOW(),3,
'Gulmarg',
'Snow activities',
3),

(NOW(),1,NOW(),4,
'Pahalgam',
'Sightseeing',
3),

(NOW(),1,NOW(),5,
'Sonmarg',
'Nature exploration',
3),

(NOW(),1,NOW(),6,
'Local Shopping',
'Handicrafts and dry fruits',
3),

(NOW(),1,NOW(),7,
'Departure',
'Airport transfer',
3);

INSERT INTO package_itinerary
(created_on,is_active,last_updated,day_no,title,description,tour_package_id)
VALUES

(NOW(),1,NOW(),1,
'Arrival Dubai',
'Hotel check-in',
4),

(NOW(),1,NOW(),2,
'Burj Khalifa',
'City sightseeing',
4),

(NOW(),1,NOW(),3,
'Desert Safari',
'Evening safari experience',
4),

(NOW(),1,NOW(),4,
'Dubai Mall',
'Shopping and entertainment',
4),

(NOW(),1,NOW(),5,
'Departure',
'Airport transfer',
4);

INSERT INTO package_itinerary
(created_on,is_active,last_updated,day_no,title,description,tour_package_id)
VALUES

(NOW(),1,NOW(),1,
'Arrival Bangkok',
'Hotel check-in',
5),

(NOW(),1,NOW(),2,
'Grand Palace',
'City sightseeing',
5),

(NOW(),1,NOW(),3,
'Floating Market',
'Local cultural experience',
5),

(NOW(),1,NOW(),4,
'Temple Tour',
'Visit famous temples',
5),

(NOW(),1,NOW(),5,
'Shopping',
'Bangkok shopping district',
5),

(NOW(),1,NOW(),6,
'Departure',
'Airport transfer',
5);