package com.arvs.ebikes.drivermotoport;

public class Api {


    public static final String DISTANCE_USER_CALCULATE = "http://pragyaonlinemarketing.com/bike/api/index.php/Distance_user_calculate_api";
//    Parameters: user_latitude,user_longitude,mobile,user_id

    public static final String DRIVER_REGISTRATION = "http://pragyaonlinemarketing.com/bike/api/index.php/Driver_registration_api";
//    Parameters: first_name,last_name,mobile,email

    public static final String DRIVER_LOCATION = "http://pragyaonlinemarketing.com/bike/api/index.php/Driver_location_api";
//    Parameter:  driver_unique_id,driver_latitude,driver_longitude,bearing,speed,phone_battery

    public static final String DRIVER_PROFILE_UPDATE = "http://pragyaonlinemarketing.com/bike/api/index.php/Driver_profile_update_api";
//    Parameters: first_name,last_name,mobile,email

    public static final String DRIVER_VERIFICATION = "http://pragyaonlinemarketing.com/bike/api/index.php/Driver_verification_api";
//    Parameters: mobile,driver_unique_id

    public static final String GET_DRIVER_PROFIE = "http://pragyaonlinemarketing.com/bike/api/index.php/Driver_profile_api?mobile=9958704097";

    public static final String GET_USER_PROFILE = "http://pragyaonlinemarketing.com/bike/api/index.php/User_profile_api?mobile=9958704097";

    public static final String USER_LOGIN = "http://pragyaonlinemarketing.com/bike/api/index.php/User_login_api";
//    Parameters: mobile,password

    public static final String USER_BOOK_RIDE_HISTORY = "http://pragyaonlinemarketing.com/bike/api/index.php/Book_ride_history_api?mobile=9958704097";

    public static final String USER_CANCEL_RIDE = "http://pragyaonlinemarketing.com/bike/api/index.php/Book_ride_cancel_api?mobile=9958704097";

    public static final String USER_CHANGE_PASSWORD = "http://pragyaonlinemarketing.com/bike/api/index.php/User_change_password_api";
//    Parameters: mobile, password

    public static final String USER_FORGOT_PASSWORD = "http://pragyaonlinemarketing.com/bike/api/index.php/User_forget_password_api?mobile=";
//    public static final String USER_FORGOT_PASSWORD = "http://pragyaonlinemarketing.com/bike/api/index.php/User_forget_password_api?mobile=9958704097";

    public static final String USER_PROFILE_UPDATE = "http://pragyaonlinemarketing.com/bike/api/index.php/User_profile_update_api";

    public static final String USER_SIGN_UP = "http://pragyaonlinemarketing.com/bike/api/index.php/User_signup_api";
//    Parameters: first_name,last_name,email,mobile,password

    public static final String METRO_STATION_LIST = "http://pragyaonlinemarketing.com/bike/api/index.php/Location_api";

//    public static final String FIND_BIKE_LIST = "http://pragyaonlinemarketing.com/bike/api/index.php/Find_bike_api?metro_station_id=1";
    public static final String FIND_BIKE_LIST = "http://pragyaonlinemarketing.com/bike/api/index.php/Find_bike_api?metro_station_id=";

    public static final String SELF_RIDE_BOOKING = "http://pragyaonlinemarketing.com/bike/api/index.php/Book_self_ride_api";
//    Parameters: user_name, bike_model_no,start_date,end_date,pickup_location,mobile,pick_location_id,
//    date format: 2018-09-26 15:21:27

    public static final String SELF_RIDE_HISTORY = "http://pragyaonlinemarketing.com/bike/api/index.php/Self_ride_history_api?mobile=9958704097";

    public static final String SELF_RIDE_CANCEL = "http://pragyaonlinemarketing.com/bike/api/index.php/Book_self_ride_cancel_api?mobile=9958704097";
}
