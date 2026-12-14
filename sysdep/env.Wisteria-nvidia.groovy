#!groovy

SCALE_NETCDF_C        = "/work/gz06/n49000/lib//netcdf"
SCALE_NETCDF_F        = "/work/gz06/n49000/lib//netcdf-fortran"
SCALE_HDF             = "/work/gz06/n49000/lib//hdf5"

env.PATH               = "/work/opt/local/x86_64/cores/cuda/12.2/nsight-systems-2023.2.3:/work/opt/local/x86_64/cores/cuda/12.2/nsight-compute-2023.2.2:/work/opt/local/x86_64/cores/cuda/12.2/bin:/work/opt/local/x86_64/cores/nvidia/24.11/Linux_x86_64/24.11/comm_libs/mpi/bin:/work/opt/local/x86_64/cores/nvidia/24.11/Linux_x86_64/24.11/compilers/extras/qd/bin:/work/opt/local/x86_64/cores/nvidia/24.11/Linux_x86_64/24.11/compilers/bin:/work/opt/local/x86_64/cores/nvidia/24.11/Linux_x86_64/24.11/cuda/bin:/work/gz06/n49000/.pyenv/shims:/home/n49000/.local/bin:/home/n49000/bin:/home/n49000/.vscode-server/extensions/ms-python.debugpy-2026.7.13341008/bundled/scripts/noConfigScripts:/home/n49000/.vscode-server/cli/servers/Stable-c1c08d4bc39acf595a956a93846b9cd257d466af/server/bin/remote-cli:/work/gz06/SCALE/bin/:/home/n49000/.local/bin:/home/n49000/bin:/work/gz06/SCALE/bin/:/work/gz06/n49000/.pyenv/bin:/home/n49000/.local/bin:/home/n49000/bin:/usr/share/Modules/bin:/usr/local/bin:/usr/bin:/usr/local/sbin:/usr/sbin"
env.LIBRARY_PATH       = "/work/opt/local/x86_64/cores/cuda/12.2/lib64:/work/opt/local/x86_64/cores/cuda/12.2/lib64/stubs"
env.PATH_ANALYSIS            = "/work/gz06/n49000/.pyenv/shims:/work/gz06/n49000/.pyenv/bin:/home/n49000/.local/bin:/home/n49000/bin:/usr/share/Modules/bin:/usr/local/bin:/usr/bin:/usr/local/sbin:/usr/sbin"
env.LD_LIBRARY_PATH_ANALYSIS = ""

env.SCALE_FE_SYS         = "Aquarius"
env.SCALE                = "/work/gz06/n49000/scale_openacc/"
env.SCALE_ENABLE_OPENMP  = "F"
env.SCALE_ENABLE_OPENACC = "T"
env.SCALE_DEVELOP        = "T"
env.SCALE_NETCDF_INCLUDE = "-I${SCALE_NETCDF_C}/include -I${SCALE_NETCDF_F}/include"
env.SCALE_NETCDF_LIBS    = "-L${SCALE_NETCDF_F}/lib -lnetcdff  -L${SCALE_NETCDF_C}/lib -lnetcdf -L${SCALE_HDF}/lib  -lm"
env.AQUARIUS_GROUP       = "gz06"
env.AQUARIUS_NETCDF_PREFIX = "/work/gz06/n49000/lib/"
env.SCALE_ARTIFACT_DIR   = "/home/ykawai/Qsync2/Jenkins/"

