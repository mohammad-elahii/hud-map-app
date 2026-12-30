# Keep kotlinx.serialization serializers and @Serializable routes/models
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt

-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.example.hudmapapp.**$$serializer { *; }
-keepclassmembers class com.example.hudmapapp.** {
    *** Companion;
}
-keepclasseswithmembers class com.example.hudmapapp.** {
    kotlinx.serialization.KSerializer serializer(...);
}
