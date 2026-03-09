// src/features/admin/layouts/AdminLayout.jsx
import React from 'react';
import {Outlet, Link, useLocation, useNavigate} from 'react-router-dom';
import styles from './AdminLayout.module.scss';
import RequireAuth from "../components/RequireAdminAuth";
import {useDispatch} from "react-redux";
import {logout} from "../redux/slices/authSlice";
import {
    MdDashboard,
    MdInventory2,
    MdShoppingCart,
    MdPeople,
    MdCategory,
    MdLocalShipping,
    MdLogout
} from "react-icons/md";

const AdminLayout = () => {
    const location = useLocation();
    const dispatch = useDispatch();
    const navigate = useNavigate();

    const menuItems = [
        {label: "Tổng quan", path: "/admin/dashboard", icon: <MdDashboard />},
        {label: "Quản lý sản phẩm", path: "/admin/product-management", icon: <MdInventory2 />},
        {label: "Quản lý đơn hàng", path: "/admin/order-management", icon: <MdShoppingCart />},
        {label: "Quản lý tài khoản", path: "/admin/account-management", icon: <MdPeople />},
        {label: "Quản lý danh mục", path: "/admin/category-management", icon: <MdCategory />},
        {label: "Nhà cung cấp & thương hiệu", path: "/admin/supplier-management", icon: <MdLocalShipping />},
    ];

    const handleLogout = () => {
        dispatch(logout())
        navigate('/login', {replace: true})
    }

    return (
        <div className={styles.container}>
            <aside className={styles.sidebar}>
                <h2 className={styles.logo}>ADMIN</h2>

                <ul className={styles.menu}>
                    {menuItems.map(item => (
                        <li
                            key={item.path}
                            className={location.pathname === item.path ? styles.active : ""}
                        >
                            <Link to={item.path}>
                                <span className={styles.icon}>{item.icon}</span>
                                <span>{item.label}</span>
                            </Link>
                        </li>
                    ))}

                    <li onClick={handleLogout}>
                        <Link>
                            <span className={styles.icon}><MdLogout /></span>
                            <span>Đăng xuất</span>
                        </Link>
                    </li>
                </ul>
            </aside>

            <main className={styles.content}>
                <Outlet/>
            </main>
        </div>
    );
};

export default AdminLayout;
