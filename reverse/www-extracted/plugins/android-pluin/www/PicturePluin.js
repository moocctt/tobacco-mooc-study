cordova.define("android-pluin.android-pluin", function(require, exports, module) {
var exec = require('cordova/exec');

exports.coolMethod = function (arg0, success, error) {
    exec(success, error, "ToastUtils", "show", [arg0]);
}


});
