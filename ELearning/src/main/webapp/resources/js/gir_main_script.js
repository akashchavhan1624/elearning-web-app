$(document).ready(function(){

    // Check if user has scolled 100px from top and fix the navbar 

    $(window).scroll(function(){
        var uScroll = $(window).scrollTop();
        if(uScroll > 100) {
            $('.gl_nav').addClass('fixed');
        }
        else {
            $('.gl_nav').removeClass('fixed');
        }
    });

});