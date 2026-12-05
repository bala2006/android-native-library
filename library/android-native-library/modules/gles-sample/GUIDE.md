# gles-sample
Create GLSurfaceView, setEGLContextClientVersion(2), setRenderer(GlesOrb()), use RENDERMODE_WHEN_DIRTY for static sample. Pair onResume/onPause with lifecycle; release via queueEvent while context is current. Test actual device and handle failure/fallback.
