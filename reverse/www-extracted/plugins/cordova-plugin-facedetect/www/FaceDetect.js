cordova.define("cordova-plugin-x-facedetect.FaceDetect", function(require, exports, module) {
var exec = require('cordova/exec');

let FaceDetect = {

    register:(args, success, failed)=>{
        exec(success, failed, "FaceDetectPlugin", 'register', args);
    },

    login:(args, success, failed)=>{
        exec(success, failed, "FaceDetectPlugin", 'login', args);
    },
}

module.exports = FaceDetect;

});
