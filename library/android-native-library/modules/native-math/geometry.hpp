#pragma once
#include <cmath>
#include <algorithm>
#include <stdexcept>
namespace anl {
inline bool valid_dimension(int v){return v>=0 && (v%4==0 || v%6==0 || v%8==0);}
inline double inner_radius(double outer,double inset){if(!std::isfinite(outer)||!std::isfinite(inset)||outer<0||inset<0)throw std::invalid_argument("radius");return std::max(0.0,outer-inset);}
inline double wave(double phase,int segment,double lag,double amplitude){if(!std::isfinite(phase)||!std::isfinite(lag)||!std::isfinite(amplitude)||segment<0)throw std::invalid_argument("wave");return std::sin(phase-segment*lag)*amplitude;}
}
