/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.cvm.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ChcImportResult extends AbstractModel {

    /**
    * <p>服务器设备序列号</p>
    */
    @SerializedName("SerialNumber")
    @Expose
    private String SerialNumber;

    /**
    * <p>CHC 唯一标识</p><p>仅当成功导入后值不为空</p>
    */
    @SerializedName("ChcId")
    @Expose
    private String ChcId;

    /**
    * <p>服务器导入结果</p><p>枚举值：</p><ul><li>SUCCESS： 导入成功</li><li>FAILED： 导入失败</li><li>UNKNOWN： 未知异常，请联系技术支持</li></ul>
    */
    @SerializedName("Result")
    @Expose
    private String Result;

    /**
    * <p>导入错误码</p><p>枚举值：</p><ul><li>SN_NOT_FOUND_IN_CMDB： 该设备 SN 在 CMDB 中未找到，请确认设备已完成上架</li><li>INVALID_BUSINESS_MODULE： 该设备所属业务模块不正确，请确认设备已完成上架</li><li>SN_ALREADY_EXISTS： 该设备 SN 已导入，请勿重复操作</li></ul><p>仅当导入任务失败时值不为空；当 Result=UNKNOWN 时为空字符串</p>
    */
    @SerializedName("ErrorCode")
    @Expose
    private String ErrorCode;

    /**
    * <p>导入错误信息</p><p>与错误码一一对应，人工可读信息</p>
    */
    @SerializedName("ErrorMsg")
    @Expose
    private String ErrorMsg;

    /**
     * Get <p>服务器设备序列号</p> 
     * @return SerialNumber <p>服务器设备序列号</p>
     */
    public String getSerialNumber() {
        return this.SerialNumber;
    }

    /**
     * Set <p>服务器设备序列号</p>
     * @param SerialNumber <p>服务器设备序列号</p>
     */
    public void setSerialNumber(String SerialNumber) {
        this.SerialNumber = SerialNumber;
    }

    /**
     * Get <p>CHC 唯一标识</p><p>仅当成功导入后值不为空</p> 
     * @return ChcId <p>CHC 唯一标识</p><p>仅当成功导入后值不为空</p>
     */
    public String getChcId() {
        return this.ChcId;
    }

    /**
     * Set <p>CHC 唯一标识</p><p>仅当成功导入后值不为空</p>
     * @param ChcId <p>CHC 唯一标识</p><p>仅当成功导入后值不为空</p>
     */
    public void setChcId(String ChcId) {
        this.ChcId = ChcId;
    }

    /**
     * Get <p>服务器导入结果</p><p>枚举值：</p><ul><li>SUCCESS： 导入成功</li><li>FAILED： 导入失败</li><li>UNKNOWN： 未知异常，请联系技术支持</li></ul> 
     * @return Result <p>服务器导入结果</p><p>枚举值：</p><ul><li>SUCCESS： 导入成功</li><li>FAILED： 导入失败</li><li>UNKNOWN： 未知异常，请联系技术支持</li></ul>
     */
    public String getResult() {
        return this.Result;
    }

    /**
     * Set <p>服务器导入结果</p><p>枚举值：</p><ul><li>SUCCESS： 导入成功</li><li>FAILED： 导入失败</li><li>UNKNOWN： 未知异常，请联系技术支持</li></ul>
     * @param Result <p>服务器导入结果</p><p>枚举值：</p><ul><li>SUCCESS： 导入成功</li><li>FAILED： 导入失败</li><li>UNKNOWN： 未知异常，请联系技术支持</li></ul>
     */
    public void setResult(String Result) {
        this.Result = Result;
    }

    /**
     * Get <p>导入错误码</p><p>枚举值：</p><ul><li>SN_NOT_FOUND_IN_CMDB： 该设备 SN 在 CMDB 中未找到，请确认设备已完成上架</li><li>INVALID_BUSINESS_MODULE： 该设备所属业务模块不正确，请确认设备已完成上架</li><li>SN_ALREADY_EXISTS： 该设备 SN 已导入，请勿重复操作</li></ul><p>仅当导入任务失败时值不为空；当 Result=UNKNOWN 时为空字符串</p> 
     * @return ErrorCode <p>导入错误码</p><p>枚举值：</p><ul><li>SN_NOT_FOUND_IN_CMDB： 该设备 SN 在 CMDB 中未找到，请确认设备已完成上架</li><li>INVALID_BUSINESS_MODULE： 该设备所属业务模块不正确，请确认设备已完成上架</li><li>SN_ALREADY_EXISTS： 该设备 SN 已导入，请勿重复操作</li></ul><p>仅当导入任务失败时值不为空；当 Result=UNKNOWN 时为空字符串</p>
     */
    public String getErrorCode() {
        return this.ErrorCode;
    }

    /**
     * Set <p>导入错误码</p><p>枚举值：</p><ul><li>SN_NOT_FOUND_IN_CMDB： 该设备 SN 在 CMDB 中未找到，请确认设备已完成上架</li><li>INVALID_BUSINESS_MODULE： 该设备所属业务模块不正确，请确认设备已完成上架</li><li>SN_ALREADY_EXISTS： 该设备 SN 已导入，请勿重复操作</li></ul><p>仅当导入任务失败时值不为空；当 Result=UNKNOWN 时为空字符串</p>
     * @param ErrorCode <p>导入错误码</p><p>枚举值：</p><ul><li>SN_NOT_FOUND_IN_CMDB： 该设备 SN 在 CMDB 中未找到，请确认设备已完成上架</li><li>INVALID_BUSINESS_MODULE： 该设备所属业务模块不正确，请确认设备已完成上架</li><li>SN_ALREADY_EXISTS： 该设备 SN 已导入，请勿重复操作</li></ul><p>仅当导入任务失败时值不为空；当 Result=UNKNOWN 时为空字符串</p>
     */
    public void setErrorCode(String ErrorCode) {
        this.ErrorCode = ErrorCode;
    }

    /**
     * Get <p>导入错误信息</p><p>与错误码一一对应，人工可读信息</p> 
     * @return ErrorMsg <p>导入错误信息</p><p>与错误码一一对应，人工可读信息</p>
     */
    public String getErrorMsg() {
        return this.ErrorMsg;
    }

    /**
     * Set <p>导入错误信息</p><p>与错误码一一对应，人工可读信息</p>
     * @param ErrorMsg <p>导入错误信息</p><p>与错误码一一对应，人工可读信息</p>
     */
    public void setErrorMsg(String ErrorMsg) {
        this.ErrorMsg = ErrorMsg;
    }

    public ChcImportResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ChcImportResult(ChcImportResult source) {
        if (source.SerialNumber != null) {
            this.SerialNumber = new String(source.SerialNumber);
        }
        if (source.ChcId != null) {
            this.ChcId = new String(source.ChcId);
        }
        if (source.Result != null) {
            this.Result = new String(source.Result);
        }
        if (source.ErrorCode != null) {
            this.ErrorCode = new String(source.ErrorCode);
        }
        if (source.ErrorMsg != null) {
            this.ErrorMsg = new String(source.ErrorMsg);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SerialNumber", this.SerialNumber);
        this.setParamSimple(map, prefix + "ChcId", this.ChcId);
        this.setParamSimple(map, prefix + "Result", this.Result);
        this.setParamSimple(map, prefix + "ErrorCode", this.ErrorCode);
        this.setParamSimple(map, prefix + "ErrorMsg", this.ErrorMsg);

    }
}

