public static void updateProperty(
        Context context,
        int position,
        String title,
        String address,
        String price,
        String area,
        String rooms) {

    try {
        JSONArray properties = getProperties(context);

        if (position < 0 || position >= properties.length()) {
            return;
        }

        JSONObject property = new JSONObject();

        property.put("title", title);
        property.put("address", address);
        property.put("price", price);
        property.put("area", area);
        property.put("rooms", rooms);

        properties.put(position, property);

        SharedPreferences prefs =
            context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        prefs.edit()
            .putString(KEY_PROPERTIES, properties.toString())
            .apply();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
