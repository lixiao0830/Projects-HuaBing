package com.hypaintbrush.app.base;


public class Constant {

    public static final int MinLoadDataNum=50;
    public static final int MaxLoadDataNum=10000;

    public static final int NanValue=-5555;

    public static final int StreamTypeM3U=1001;
    public static final int StreamTypeXC=1002;
    public static final int StreamTypeNone=-1001;
    public static final int StreamTypeLive=10021;
    public static final int StreamTypeVod=10022;
    public static final int StreamTypeSeries=10023;
    public static final int StreamTypeLiveClick=10024;

    public static final int LanguageEnglish=3000;
    public static final int LanguageFrench=3001;
    public static final int LanguageDeutsch=3002;
    public static final int LanguageNetherlands=3003;
    public static final int LanguageItaliano=3004;
    public static final int LanguagePortugal=3005;
    public static final int LanguageBrazil=3006;
    public static final int LanguageArab=3007;


    public static final int AutomaticEverTime=3100;
    public static final int AutomaticEveryDay=3101;
    public static final int AutomaticTowDay=3102;
    public static final int AutomaticSevenDay=3103;
    public static final int AutomaticManual=3104;

    public static final int TimeFormat12=3200;
    public static final int TimeFormat24=3201;

    public static final int DarkTheme=3301;
    public static final int LightTheme=3302;
    public static final int NatureTheme=3303;
    public static final int OceanTheme=3304;
    public static final int LycheeTheme=3305;
    public static final int WampeeTheme=3306;
    public static final int CarambolaTheme=3307;
    public static final int ThemeCustom=3308;
    public static final int ThemeSystem=3309;

    public static final int SubscribeEdit = 4000;
    public static final int SubscribeCancel = 4001;
    public static final int SubscribeEditUpdate = 4002;
    public static final int SubscribeDelete = 4003;
    public static final int SubscribeXcListUpdate = 4004;
    public static final int SubscribeM3uListUpdate = 4005;
    public static final int SubscribeReload = 4006;
    public static final int SubscribeConnect = 4007;



    public static final int SortUnspecified = 5000;
    public static final int SortAToZ = 5001;
    public static final int SortZToA = 5002;
    public static final int SortRecently = 5003;


    public static final int RefreshRecentData=6001;
    public static final int RefreshFavouriteData=6002;
    public static final int RefreshCategoryData=6003;
    public static final int RefreshPlayListLiveData=6004;
    public static final int RefreshPlayListVodData=6005;
    public static final int RefreshPlayListSeriesData=6006;
    public static final int RefreshPlayListM3UData=6007;

    public static final int AccountInfoDialog = 7000;
    public static final int UnlockSpecialDialog = 7001;
    public static final int ChangeLanguageDialog = 7002;
    public static final int AppearanceDialog = 7003;
    public static final int AutomaticDialog = 7004;
    public static final int ClearCacheDialog = 7005;
    public static final int TimeFormatDialog = 7006;
    public static final int SubtitleSetDialog = 7007;

    public static final int DataParseSuccess=8000;
    public static final int DataParseComplete=8001;
    public static final int DataParseError=8002;


    public static final int HomePlayLiveTv = 8100;
    public static final int HomePlayMovies = 8101;
    public static final int HomePlaySeries = 8102;
    public static final int HomePlayCatchUp = 8103;
    public static final int HomePlayM3U = 8104;
    public static final int HomeMyPlayLists = 8200;
    public static final int HomeMySettings = 8201;

    public static final int QrPushUrl=9000;
    public static final int QrPushUrlM3U=9001;
    public static final int QrPushUrlXC=9002;
    public static final int QrPushUrlNone=9003;

    public static final int FocusTabLayout=2001;
    public static final int FocusSeriesCategory=2002;
    public static final int FocusNavigation=2003;



    public static final String CurrentAppearance="CurrentAppearance";
    public static final String SystemAppearance="SystemAppearance";
    public static final String CurrentLanguage="CurrentLanguage";
    public static final String UnlockSpecialPassword="UnlockSpecialPassword";
    public static final String CurrentAutomatic="CurrentAutomatic";
    public static final String CurrentAutomaticTime="CurrentAutomaticTime";
    public static final String CurrentTimeFormat="CurrentTimeFormat";
    public static final String CurrentEnableSubtitle="CurrentEnableSubtitle";
    public static final String CurrentFollowTheme="CurrentFollowTheme";
    public static final String CurrentSubtitleSize="CurrentSubtitleSize";

    public static final String SubtitleColorRed="SubtitleColorRed";
    public static final String SubtitleColorGreen="SubtitleColorGreen";
    public static final String SubtitleColorBlue="SubtitleColorBlue";

    public static final String SubtitleBackgroundRed="SubtitleBackgroundRed";
    public static final String SubtitleBackgroundGreen="SubtitleBackgroundGreen";
    public static final String SubtitleBackgroundBlue="SubtitleBackgroundBlue";

    public static final String CurrentSubtitleBackground="CurrentSubtitleBackground";
    public static final String LanguageChange="LanguageChange";

    public static final String IsFirstLaunch="IsFirstLaunch";

    public static final String CastBaseUrl="https://api.themoviedb.org/";
    public static final String CastSubUrl="3/search/person?include_adult=false&language=en-US&page=1&query=";
    public static final String CastCoverUrl="https://image.tmdb.org/t/p/original/";
    public static final String CastKey="2e37f6d1dd79fd5ed5cff8b585493508";
    public static final String CastToken="Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIyZTM3ZjZkMWRkNzlmZDVlZDVjZmY4YjU4NTQ5MzUwOCIsIm5iZiI6MTU3NTI2OTgyMy4wOTUsInN1YiI6IjVkZTRiNWJmMTEzODZjMDAxMzUwYmM2NSIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.mBzGT1hBW2K6RXGam8gW5NsaK1suyQ7jzWV2NNQCeHk";

    public static boolean isLiveListAdapterFocus=false;

}
