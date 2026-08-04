package com.example.heritagemaps;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

public class PlaceDetailActivity extends AppCompatActivity implements OnMapReadyCallback {

    public static final int MY_PERMISSIONS_REQUEST_CAMERA = 100;
    public static final String ALLOW_KEY = "ALLOWED";
    public static final String CAMERA_PREF = "camera_pref";

    private BottomSheetBehavior<LinearLayout> bottomSheetBehavior;
    private PlaceData currentPlace;

    // ──────────────────────────────────────────────
    //  Heritage Place Data
    // ──────────────────────────────────────────────
    static class PlaceData {
        String name, location, category, year, type, visits, description, coords;
        double lat, lng;

        PlaceData(String name, String location, String category, String year,
                  String type, String visits, String description,
                  double lat, double lng) {
            this.name        = name;
            this.location    = location;
            this.category    = category;
            this.year        = year;
            this.type        = type;
            this.visits      = visits;
            this.description = description;
            this.lat         = lat;
            this.lng         = lng;
            this.coords      = String.format("%.4f° N, %.4f° E", lat, lng);
        }
    }

    private static final PlaceData[] PLACES = {
            new PlaceData("Ang Parola ng Cape Bojeador","Burgos, Ilocos Norte","National Historical Commission of the Philippines","Est. 1887","Cultural","3M+",
                    "Designed by Engineer Magin Pers y Pers in 1887. It was repaired and completed by the Servicio de Faros " +
                            "under Engineer Guillermo Brockman in 1890. It was built as a First-Order Lighthouse with a tower and pavilions " +
                            "on the hill known as Vigia de Nagparitan in the town of Burgos. It has served as a guiding light for sea vessels " +
                            "from 1892 up to the present. It is a unique example of 19th-century lighthouse and architecture. It was declared " +
                            "a National Historical Landmark by the National Historical Institute on August 13, 2004, and a National Cultural " +
                            "Treasure by the National Museum on June 20, 2005.",
                    18.512099, 120.597595),
            new PlaceData("Bahay ni Luna","Badoc, Ilocos Norte","National Historical Commission of the Philippines","Est. 19th c.","Historical","2M+",
                    "The ancestral home of Juan Luna, located in Badoc. It is historically significant " +
                            "as the birthplace of Juan Luna and is also associated with his brother Antonio Luna, " +
                            "a hero of the Philippine Revolution. The original house, built in the 19th century in " +
                            "the traditional bahay na bato style, was destroyed by fire in 1861 but later reconstructed " +
                            "and restored by the National Historical Institute in 1977. Today, it serves as a museum " +
                            "that showcases the lives, achievements, and contributions of the Luna brothers, and it " +
                            "was declared a National Historical Landmark in 1976 for its cultural and historical importance.",
                    17.927153, 120.476949),
            new PlaceData("Church of Paoay","Paoay, Ilocos Norte","National Historical Commission of the Philippines","Est. 1593","Religious","1.5M+",
                    "The Church of Paoay was founded by Augustinian missionaries in 1593. The cornerstone " +
                            "of the church was laid in 1704, followed by the convent in 1707 and the bell tower in 1793. " +
                            "Even before its completion, the church was already in use and was maintained by the local " +
                            "people through the joint efforts of church and town officials. It was formally inaugurated " +
                            "on February 28, 1896. The church suffered damage from earthquakes in 1706 and 1927. Its " +
                            "bell tower also served as an observation post for Katipuneros during the Philippine Revolution " +
                            "and for guerrilla fighters during the Japanese occupation.",
                    18.061742, 120.520994),
            new PlaceData("Simbahan ng Badoc","Badoc, Ilocos Norte","National Historical Commission of the Philippines","Est. 1714","Religious","500K+",
                    "The Church of Badoc was built by Augustinian priests. Originally a chapel of Sinait in 1591, " +
                            "it became a parish in 1714 under the patronage of Saint John the Baptist. The church and convent, " +
                            "both made of stone and brick, were strongly and artistically constructed under the supervision " +
                            "of Rev. Fr. Valentin Beovide. This church was one of the places of worship occupied by the " +
                            "Sambal rebels during the uprising of Andres Malong in 1660–1661. Juan Luna (1857–1899), a leading " +
                            "Filipino artist, was baptized in this church on October 27, 1857, and his siblings Numeriana " +
                            "and Manuel Andres were also baptized here. ",
                    17.927789, 120.475105),
            new PlaceData("Kul-labeng Historical Site","Pinili, Ilocos Norte","National Historical Commission of the Philippines","Est. 1902","Historical","400K+",
                    "Kul-labeng Historical Site in Pinili was formerly a barrio of Badoc and served as a refuge " +
                            "for Gregorio Aglipay, a revolutionary leader and Vicar General of the Filipino Revolutionary " +
                            "Government. The area witnessed encounters between Filipino revolutionary forces and American " +
                            "troops during the Philippine–American War, including a battle where around 50 American soldiers " +
                            "were defeated and an American captain was killed. After the war, it became a frequent meeting " +
                            "place for Aglipay and other Filipino priests, and it was here on May 8, 1902, that they decided " +
                            "to separate from the authority of the Roman Catholic Church, leading to the establishment of the " +
                            "Philippine Independent Church.",
                    17.948801, 120.533248),
            new PlaceData("Church of Laoag","Laoag City, Ilocos Norte","National Historical Commission of the Philippines","Est. 1580","Religious","1M+",
                    "The Church of Laoag was originally a wooden and thatch chapel built in 1580 when Augustinian " +
                            "friars founded the parish. The current church, designed in the Italian Renaissance style, had its " +
                            "foundation laid in 1612. In 1661, it was looted by the chieftain Almazan, who seized the crown of " +
                            "the Virgin Mary and proclaimed himself king. Damaged by fire in 1843, it was repaired between 1873 " +
                            "and 1880 under the supervision of Engineer Antonio de la Camara and Fray Santiago Muniz. The church " +
                            "was occupied by revolutionists in 1898 and by American forces in 1899, and its ownership was contested " +
                            "by Aglipayans in 1901. It also hosted the Diocesan Marian Congress in 1932 and 1949.",
                    18.194135, 120.593213),
            new PlaceData("Guho ng Simbahang Katoliko ng Dingras","Dingras, Ilocos Norte","National Historical Commission of the Philippines","Est. 1598","Religious","2M+",
                    "The Ruins of the Catholic Church of Dingras are the remains of a church destroyed by an earthquake " +
                            "and fire in 1913. The structure once had a galvanized iron roof and large, sturdy walls, measuring " +
                            "about 90 steps in length and 20 steps in width, making it one of the largest churches in the Philippines. " +
                            "Originally established as a visita of Batac, it was made a parish by the Augustinians and dedicated " +
                            "to Saint Joseph, with Padre Bartolome Conrado as its first parish priest in 1598. It was reverted to " +
                            "a visita in 1603 and restored as a parish in 1605, serving as a mission center. The church was damaged " +
                            "by an earthquake in 1619, rebuilt, then later burned in 1838 and struck by lightning in 1853. The final " +
                            "reconstruction was led by Padre Ricardo Deza between 1879 and 1893, funded through the labor of polistas " +
                            "from 58 cabecerias at a cost of 28,649.31 Mexican pesos, with the assistance of Alcalde Mayor Camilo Millan.",
                    18.103362, 120.697930),
            new PlaceData("Simbahan ng Piddig","Piddig, Ilocos Norte","National Historical Commission of the Philippines","Est. 1770","Religious","600K+",
                    "The Church of Piddig was originally a visita of Dingras and became a full parish under the patronage of " +
                            "Saint Anne between 1770 and 1775. Padre Felipe Fernandez improved the nearby cemetery from 1847 to 1862. " +
                            "The church was damaged by an earthquake in 1862 and burned in 1870, after which it was rebuilt with stone " +
                            "and brick. It temporarily served as a fort for Filipino soldiers during the Philippine–American War in 1898. " +
                            "The church suffered damage again from an earthquake in March 1931 and was restored under Monsignor Arsenio Pacis. " +
                            "During World War II, it was burned by Japanese forces, and its façade was renovated in 1965. Due to structural " +
                            "damage, it was temporarily closed in September 2014, restored by the National Historical Commission of the " +
                            "Philippines from 2018 to 2019, and re-inaugurated on July 26, 2019.",
                    18.165837, 120.716759),
            new PlaceData("Ang Pinagdaungan ng USS Stingray","Caunayan Bay, Pagudpud, Ilocos Norte","National Historical Commission of the Philippines","Est. 1944","Military","300K+",
                    "The Landing Site of the USS Stingray is the coastal area where the USS Stingray, a submarine of the " +
                            "United States Navy, arrived on August 27, 1944. Fifteen soldiers led by 2nd Lt. Jose V. Valera were " +
                            "deployed here, along with several tons of weapons and equipment, in preparation for the return of American " +
                            "forces to the Philippines. The mission of the group was to locate Governor Roque B. Ablan and support the " +
                            "Ablan-Madamba guerrilla fighters who were then resisting the Japanese occupation.",
                    18.645600, 120.836800),
            new PlaceData("Abolition of Tobacco Monopoly","Laoag City, Ilocos Norte","National Historical Commission of the Philippines","Est. 1882","Historical","1,500/yr",
                    "The government tobacco monopoly was formally established in March 1782 by Governor José Basco y Vargas " +
                            "under the Royal Decree of February 9, 1780. While the monopoly increased government revenue and stimulated " +
                            "the tobacco industry, it also led to numerous abuses by government officials. The monopoly was abolished in " +
                            "1882 through the Royal Decree of June 25, 1881, during the term of Governor Fernando Primo de Rivera. The people " +
                            "erected a monument to celebrate and express their joy over the abolition of the tobacco monopoly.",
                    18.195190, 120.592591)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place_detail);

        int placeId = getIntent().getIntExtra("place_id", 1);
        currentPlace = PLACES[placeId - 1];

        LinearLayout bottomSheet = findViewById(R.id.bottom_sheet);
        bottomSheetBehavior = BottomSheetBehavior.from(bottomSheet);
        bottomSheetBehavior.setState(BottomSheetBehavior.STATE_COLLAPSED);

        ((TextView) findViewById(R.id.tv_header_title)).setText(currentPlace.name);
        ((TextView) findViewById(R.id.tv_title)).setText(currentPlace.name);
        ((TextView) findViewById(R.id.tv_location)).setText(currentPlace.location);
        ((TextView) findViewById(R.id.tv_category)).setText(currentPlace.category);
        ((TextView) findViewById(R.id.tv_year)).setText(currentPlace.year);
        ((TextView) findViewById(R.id.stat_type)).setText(currentPlace.type);
        ((TextView) findViewById(R.id.stat_visits)).setText(currentPlace.visits);
        ((TextView) findViewById(R.id.tv_description)).setText(currentPlace.description);
        ((TextView) findViewById(R.id.tv_coords)).setText(currentPlace.coords);

        // Back button
        Button btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        // Camera button
        Button btnCamera = findViewById(R.id.btn_camera);
        btnCamera.setOnClickListener(v -> handleCameraRequest());

        // Init map
        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.id_map);
        if (mapFragment != null) mapFragment.getMapAsync(this);
    }

    // ── Camera Permission ──────────────────────────

    private void handleCameraRequest() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else if (getFromPref(this, ALLOW_KEY)) {
            showSettingsAlert();
        } else if (ActivityCompat.shouldShowRequestPermissionRationale(
                this, Manifest.permission.CAMERA)) {
            showRationaleAlert();
        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    MY_PERMISSIONS_REQUEST_CAMERA);
        }
    }

    private void showRationaleAlert() {
        new AlertDialog.Builder(this)
                .setTitle("Camera Permission")
                .setMessage("Camera access is needed to capture photos at this heritage site.")
                .setNegativeButton("Not Now", (d, w) -> d.dismiss())
                .setPositiveButton("Allow", (d, w) -> {
                    d.dismiss();
                    ActivityCompat.requestPermissions(this,
                            new String[]{Manifest.permission.CAMERA},
                            MY_PERMISSIONS_REQUEST_CAMERA);
                })
                .show();
    }

    private void showSettingsAlert() {
        new AlertDialog.Builder(this)
                .setTitle("Camera Permission")
                .setMessage("Camera permission was denied. Enable it in Settings to take photos.")
                .setNegativeButton("Cancel", (d, w) -> d.dismiss())
                .setPositiveButton("Settings", (d, w) -> {
                    d.dismiss();
                    Intent i = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    i.setData(Uri.parse("package:" + getPackageName()));
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_NO_HISTORY
                            | Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
                    startActivity(i);
                })
                .show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == MY_PERMISSIONS_REQUEST_CAMERA) {
            for (int i = 0; i < permissions.length; i++) {
                if (grantResults[i] == PackageManager.PERMISSION_DENIED) {
                    if (ActivityCompat.shouldShowRequestPermissionRationale(this, permissions[i])) {
                        showRationaleAlert();
                    } else {
                        saveToPreferences(this, ALLOW_KEY, true);
                    }
                } else {
                    openCamera();
                }
            }
        }
    }

    private void openCamera() {
        startActivity(new Intent("android.media.action.IMAGE_CAPTURE"));
    }

    public static void saveToPreferences(Context context, String key, Boolean allowed) {
        context.getSharedPreferences(CAMERA_PREF, Context.MODE_PRIVATE)
                .edit().putBoolean(key, allowed).apply();
    }

    public static Boolean getFromPref(Context context, String key) {
        return context.getSharedPreferences(CAMERA_PREF, Context.MODE_PRIVATE)
                .getBoolean(key, false);
    }

    // ── Map ───────────────────────────────────────

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        LatLng position = new LatLng(currentPlace.lat, currentPlace.lng);

//        try {
//            googleMap.setMapStyle(
//                    MapStyleOptions.loadRawResourceStyle(this, R.raw.map_style_heritage));
//        } catch (Exception ignored) {}

        googleMap.addMarker(new MarkerOptions()
                .position(position)
                .title(currentPlace.name)
                .snippet(currentPlace.location)
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ROSE)));

        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(position, 15f));

        googleMap.setInfoWindowAdapter(new GoogleMap.InfoWindowAdapter() {
            @Override public android.view.View getInfoWindow(@NonNull com.google.android.gms.maps.model.Marker m) { return null; }
            @Override public android.view.View getInfoContents(@NonNull com.google.android.gms.maps.model.Marker m) {
                TextView tv = new TextView(PlaceDetailActivity.this);
                tv.setText(m.getTitle());
                tv.setTextSize(13);
                tv.setTypeface(null, Typeface.BOLD);
                tv.setTextColor(Color.parseColor("#1A3C5E"));
                tv.setPadding(24, 12, 24, 12);
                return tv;
            }
        });

        googleMap.setOnMarkerClickListener(marker -> {
            marker.showInfoWindow();
            bottomSheetBehavior.setState(BottomSheetBehavior.STATE_EXPANDED);
            return true;
        });

        googleMap.setOnMapClickListener(latLng ->
                bottomSheetBehavior.setState(BottomSheetBehavior.STATE_COLLAPSED));
    }
}
