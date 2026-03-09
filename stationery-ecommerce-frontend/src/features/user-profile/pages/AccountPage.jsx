import React from "react";
import styles from "../components/profile-content/ProfileContent.module.scss";
import {useNavigate, useLocation, Outlet} from "react-router-dom";
import clsx from "clsx";
import {useDispatch} from "react-redux";
import {logout} from "../../../redux/slices/authSlice";

export default function AccountPage() {

    const navigate = useNavigate()
    const location = useLocation()
    const dispatch = useDispatch()

    const sidebarItems = [
        {label: "Hồ sơ cá nhân", path: "/profile"},
        {label: "Lịch sử đơn hàng", path: "/profile/orders"},
    ]

    const handleLogout = () => {
        localStorage.removeItem("token")
        dispatch(logout())
        navigate("/login")
    }

    return (
        <div className={styles.container}>
            <div className={styles.layout}>

                {/* SIDEBAR */}
                <aside className={styles.sidebar}>

                    {sidebarItems.map((item) => {

                        const active = location.pathname === item.path

                        return (
                            <div
                                key={item.path}
                                className={clsx(styles.menuItem, active && styles.active)}
                                onClick={() => navigate(item.path)}
                            >
                                {item.label}
                            </div>
                        )
                    })}

                    <div
                        className={styles.menuItem}
                        onClick={handleLogout}
                    >
                        Đăng xuất
                    </div>

                </aside>

                {/* CONTENT */}
                <div className={styles.content}>
                    <Outlet />
                </div>

            </div>
        </div>
    )
}