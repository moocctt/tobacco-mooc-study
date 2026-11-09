cordova.define("cordova-plugin-nativecache", function(require, exports, module) {
var exec = require('cordova/exec');

module.exports = {

    execNative: function (functionName,params,onSuccess, onError) {
        exec(onSuccess, onError, "NativeCachePlugin", functionName, params);
    },

};

});
