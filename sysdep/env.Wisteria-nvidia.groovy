#!groovy

// spack-v1.0.1
SCALE_NETCDF_C        = "/work/gz06/n49000/lib//netcdf"
SCALE_NETCDF_F        = "/work/gz06/n49000/lib//netcdf-fortran"
SCALE_HDF             = "/work/gz06/n49000/lib//hdf5"

env.PATH               = "/opt/FJSVxtclanga/tcsds-latest/bin:/opt/local/openssh/bin:/usr/share/Modules/bin:/opt/local/openssh/bin:/usr/local/bin:/bin:/usr/bin:/usr/local/sbin:/usr/sbin"
env.LD_LIBRARY_PATH    = ""

env.PATH_ANALYSIS            = ""
env.LD_LIBRARY_PATH_ANALYSIS = ""

env.SCALE_FE_SYS         = "Aquarius"
env.SCALE                = "/work/gz06/n49000/scale_openacc/"
env.SCALE_ENABLE_OPENMP  = "T"
env.SCALE_DEVELOP        = "T"
env.SCALE_NETCDF_INCLUDE = "-I${SCALE_NETCDF_C}/include -I${SCALE_NETCDF_F}/include"
env.SCALE_NETCDF_LIBS    = "-L${SCALE_NETCDF_F}/lib -lnetcdff  -L${SCALE_NETCDF_C}/lib -lnetcdf -L${SCALE_HDF}/lib  -lm"
env.AQUARIUS_GROUP       = "gz06"
env.SCALE_ARTIFACT_DIR   = "/home/ykawai/Qsync2/Jenkins/"

