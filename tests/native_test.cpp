#include "../library/android-native-library/modules/native-math/geometry.hpp"
#include <cassert>
int main(){assert(anl::valid_dimension(54));assert(!anl::valid_dimension(10));assert(anl::inner_radius(28,8)==20);assert(std::abs(anl::wave(0,0,.4,1))<1e-9);}
