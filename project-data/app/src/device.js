import MobileDetect from 'mobile-detect';

const md = new MobileDetect(navigator.userAgent)

export const deviceInfo = {
    isMobile: md.mobile() && !md.tablet() ? true : false,
    isTablet: md.tablet() ? true : false,
    isDesktop: !md.mobile() && !md.tablet() ? true : false,
    isBot: md.is('bot'),
    
}